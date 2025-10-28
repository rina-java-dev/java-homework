package com.endava.md.development.java.internship.collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import static com.endava.md.development.java.internship.collections.TestData.*;
import static com.endava.md.development.java.internship.collections.TestUtils.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for StudentMap (unbalanced BST):
 * - Null keys forbidden; null values allowed (TreeMap-like)
 * - get/put/remove may return null
 * - keySet()/values() iterate in Student order (name asc, then older first)
 */
class StudentMapTest {


private StudentMap map;

@BeforeEach
void setUp() {
    map = newMap();
}

// helper if ad-hoc students are needed
private static Student s(String name, String yyyyMmDd) {
    return new Student(name, LocalDate.parse(yyyyMmDd), "t");
}

/* ---------- basic size / emptiness ---------- */

@Test
void newMap_isEmpty_sizeZero() {
    assertTrue(map.isEmpty());
    assertEquals(0, map.size());
}

@Test
void put_incrementsSizeForNewKey_onlyOnceForUpdates() {
    assertNull(map.put(TestData.ANA_2000, TestData.G20));       // new insert → returns null
    assertEquals(1, map.size());
    assertFalse(map.isEmpty());

    // update same key → size unchanged, returns previous value
    assertEquals(G20, map.put(ANA_2000, G21));
    assertEquals(1, map.size());
    assertEquals(G21, map.get(ANA_2000));
}

/* ---------- null/CCE handling ---------- */

@Test
void nullKey_operations_throwNPE() {
    assertThrows(NullPointerException.class, () -> map.put(null, 1));
    assertThrows(NullPointerException.class, () -> map.get(null));
    assertThrows(NullPointerException.class, () -> map.remove(null));
    assertThrows(NullPointerException.class, () -> map.containsKey(null));
}

@Test
void nonStudentKey_operations_throwCCE() {
    assertThrows(ClassCastException.class, () -> map.get("not-a-student"));
    assertThrows(ClassCastException.class, () -> map.remove(42));
    assertThrows(ClassCastException.class, () -> map.containsKey(3.14));
}

/* ---------- null values allowed ---------- */

@Test
void nullValues_allowed_getReturnsNull_containsKeyTrue_containsValueNullTrue() {
    assertNull(map.put(BOB_2001, GN));     // new mapping with null value
    assertTrue(map.containsKey(BOB_2001));
    assertNull(map.get(BOB_2001));         // value is null
    assertTrue(map.containsValue(null));   // must detect the null value
    assertEquals(1, map.size());
}

/* ---------- get / containsKey semantics ---------- */

@Test
void get_returnsPreviousValueOrNull_whenAbsentOrValueIsNull() {
    assertNull(map.get(ANA_2000)); // absent

    map.put(ANA_2000, GN);
    assertNull(map.get(ANA_2000)); // present-with-null

    map.put(ANA_2002, G22);
    assertEquals(G22, map.get(ANA_2002));
}

@Test
void containsKey_trueEvenIfValueIsNull() {
    map.put(CARL_2000, GN);
    assertTrue(map.containsKey(CARL_2000));
}

/* ---------- remove semantics ---------- */

@Test
void remove_absent_returnsNull() {
    assertNull(map.remove(s("X", "2000-01-01")));
}

@Test
void remove_leaf_oneChild_twoChildren() {
    // Build a small, predictable unbalanced shape
    // root: BOB_2000; left: ANA_2000; right: CARL_2000; ANA_2000's right child: BOB_1999
    map.put(BOB_2000, G20);   // root
    map.put(ANA_2000, G20);   // left of root
    map.put(CARL_2000, G20);  // right of root
    map.put(BOB_1999, G19);   // right of ANA_2000

    assertEquals(4, map.size());

    // 1) remove leaf: BOB_1999 is a leaf in this shape
    assertEquals(G19, map.remove(BOB_1999));
    assertEquals(3, map.size());
    assertFalse(map.containsKey(BOB_1999));

    // 2) remove node with one child: insert ALEX_2001 under ANA_2000, then remove ANA_2000
    map.put(ALEX_2001, G21);  // goes between ANA_2000 and BOB_2000
    assertEquals(4, map.size());

    assertEquals(G20, map.remove(ANA_2000)); // ANA_2000 had one child (ALEX_2001)
    assertEquals(3, map.size());
    assertFalse(map.containsKey(ANA_2000));
    assertTrue(map.containsKey(ALEX_2001)); // promoted

    // 3) remove node with two children: root (BOB_2000) currently has left (ALEX_2001) and right (CARL_2000)
    assertEquals(G20, map.remove(BOB_2000));
    assertEquals(2, map.size());
    assertFalse(map.containsKey(BOB_2000));

    // Tree remains valid
    assertTrue(map.containsKey(ALEX_2001));
    assertTrue(map.containsKey(CARL_2000));
}

/* ---------- ordering (in-order traversal) ---------- */

@Test
void keySet_isInStudentOrdering_nameAsc_thenOlderFirst() {
    map.put(BOB_2001, G24);
    map.put(ANA_2002, G22);
    map.put(ANA_2000, G20);
    map.put(BOB_1999, G23);

    List<String> ordered = new ArrayList<>();
    for (Student st : map.keySet()) {
        ordered.add(st.getName() + ":" + st.getDateOfBirth());
    }

    assertEquals(
            List.of(
                    "Ana:2000-05-10", // same name -> older (earlier DOB) first
                    "Ana:2002-05-10",
                    "Bob:1999-03-01",
                    "Bob:2001-07-07"
            ),
            ordered
    );
}

@Test
void values_followKeyInOrder_traversalSnapshot() {
    // Keys in-order expected: (Ana,2000)->1, (Ana,2001)->2, (Bob,1999)->3
    Student a = s("Ana", "2000-01-01");
    Student b = s("Ana", "2001-01-01");
    Student c = s("Bob", "1999-01-01");

    map.put(b, 2);
    map.put(c, 3);
    map.put(a, 1);

    assertEquals(List.of(1, 2, 3), listOf(map.values()));
}

/* ---------- putAll / clear / entrySet ---------- */

@Test
void putAll_then_clear() {
    Map<Student,Integer> source = new HashMap<>();
    Student s1 = s("A", "2000-01-01");
    Student s2 = s("B", "2000-01-01");
    Student s3 = s("C", "2000-01-01");

    source.put(s1, GN); // allow null value
    source.put(s2, 2);
    source.put(s3, 3);

    map.putAll(source);
    assertEquals(3, map.size());
    assertTrue(map.containsKey(s1));
    assertNull(map.get(s1));
    assertEquals(2, map.get(s2));

    map.clear();
    assertTrue(map.isEmpty());
    assertEquals(0, map.size());
    assertNull(map.get(s2)); // absent after clear
}

@Test
void entrySet_unsupported() {
    assertThrows(UnsupportedOperationException.class, () -> map.entrySet());
}
}