package com.endava.md.development.java.internship.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

public class TestUtils {
    private TestUtils() {}
    public static <T> List<T> listOf(Collection<T> c) { return new ArrayList<>(c); }

    public static StudentMap newMap() {
        return new StudentMap();
    }

    public static StudentMap newMapWith(Map<Student,Integer> data) {
        StudentMap m = new StudentMap();
        m.putAll(data);
        return m;
    }

    public static void assertKeysInOrder(StudentMap m, List<Student> expected) {
        assertIterableEquals(expected, m.keySet(),
                "keySet() must iterate in sorted order");
    }

    public static void assertValuesInOrder(StudentMap m, List<Integer> expected) {
        assertIterableEquals(expected, m.values(),
                "values() must follow keys’ sorted order");
    }
}
