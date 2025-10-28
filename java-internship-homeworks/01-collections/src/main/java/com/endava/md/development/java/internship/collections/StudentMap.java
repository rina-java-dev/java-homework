package com.endava.md.development.java.internship.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/**
 * A simple Map<Student, Integer> backed by an unbalanced Binary Search Tree (BST).
 * <p>
 * - Keys: Student (must be non-null and Comparable via Student#compareTo)
 * - Values: Integer (may be null)
 * - Ordering: natural order of Student (compareTo)
 * - Performance: O(h) for get/put/remove where h is tree height (can degrade to O(n) in the worst case)
 * <p>
 * This implementation intentionally avoids “live” views for keySet/values/entrySet.
 * keySet() and values() return snapshot collections in ascending key order.
 * entrySet() is not implemented for the homework (throws UOE).
 */

public class StudentMap implements Map<Student, Integer> {

    /**
     * Internal BST node: stores one key/value pair and links to left/right subtrees.
     * Node is “dumb” (no behavior like insert/remove); all algorithms live in StudentMap.
     */

    private static final class Node {
        Student key;
        Integer value;
        Node left, right;

        Node(Student key, Integer value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node root;
    private int numberOfEntries;

    /* ============================ Utilities ============================== */

    /**
     * Iteratively searches the BST for an exact key match.
     *
     * @param searchKey non-null Student
     * @return the Node containing the key, or null if not found
     * <p>
     * Walks down the tree by repeatedly choosing left/right subtree based on ordering.
     */
    private Node findNode(Student searchKey) {
        Node current = root;
        while (current != null) {
            int ordering = searchKey.compareTo(current.key);
            if (ordering == 0) return current;
            current = (ordering < 0) ? current.left : current.right;
        }
        return null;
    }

    private Iterable<Node> nodesInOrder() {
        // Returns an Iterable so we can use: for (Node n : nodesInOrder()) { ... }
        return () -> new Iterator<>() {
            private final Deque<Node> stack = new ArrayDeque<>();
            private Node current = root;

            @Override
            public boolean hasNext() {
                return current != null || !stack.isEmpty();
            }

            @Override
            public Node next() {
                if (!hasNext()) throw new NoSuchElementException();
                // Go left as far as possible
                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }
                // Visit
                Node visit = stack.pop();
                // Then proceed to right subtree
                current = visit.right;
                return visit;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }


    /* ============================ Map core ============================== */


    @Override
    public int size() {
        return numberOfEntries;
    }


    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public boolean containsKey(Object keyCandidate) {
        if (keyCandidate == null) throw new NullPointerException("key");
        if (!(keyCandidate instanceof Student)) throw new ClassCastException("Key is not a Student");
        return findNode((Student) keyCandidate) != null;
    }

    @Override
    public boolean containsValue(Object valueCandidate) {
        for (Node n : nodesInOrder()) {
            if (Objects.equals(n.value, valueCandidate)) return true;
        }
        return false;
    }

    @Override
    public Integer get(Object keyCandidate) {
        if (keyCandidate == null) throw new NullPointerException("key");
        if (!(keyCandidate instanceof Student)) throw new ClassCastException("Key is not a Student");
        Node node = findNode((Student) keyCandidate);
        return (node == null) ? null : node.value;
    }

    @Override
    public Integer put(Student key, Integer value) {
        if (key == null) throw new NullPointerException("key");  // null keys are forbidden

        // Empty tree: create root
        if (root == null) {
            root = new Node(key, value);
            numberOfEntries = 1;
            return null;
        }

        // Iterative BST insert/update:
        //  - If key exists: replace value in-place and return previous value.
        //  - If not: link a new leaf under the last non-null parent.
        Node current = root;
        Node parent = null;
        int lastCmp = 0;

        while (current != null) {
            lastCmp = key.compareTo(current.key);
            if (lastCmp == 0) {
                Integer previous = current.value; // may be null
                current.value = value;             // overwrite value
                return previous;
            }

            parent = current;
            current = (lastCmp < 0) ? current.left : current.right;
        }

        // current is null here; attach new node under parent
        Node inserted = new Node(key, value);
        if (lastCmp < 0) parent.left = inserted;
        else parent.right = inserted;
        numberOfEntries++;
        return null;
    }

    @Override
    public Integer remove(Object keyCandidate) {
        if (keyCandidate == null) throw new NullPointerException("key");
        if (!(keyCandidate instanceof Student)) throw new ClassCastException("Key is not a Student");
        Student key = (Student) keyCandidate;

        Node current = root;
        Node parent = null;

        // 1) Search for the node to remove (track parent to relink pointers later)
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp == 0) break;     // found
            parent = current;
            current = (cmp < 0) ? current.left : current.right;
        }
        if (current == null) return null; // not present

        Integer removedValue = current.value; // value to return

        // 2) If node has two children:
        //    Replace its key/value with the in-order successor (min of right subtree),
        //    then delete that successor node, which has at most one child.
        if (current.left != null && current.right != null) {
            Node succParent = current;
            Node successor = current.right;
            // Find leftmost node in right subtree
            while (successor.left != null) {
                succParent = successor;
                successor = successor.left;
            }
            // Copy successor's data into current
            current.key = successor.key;
            current.value = successor.value;
            // Now set up to actually remove the successor node
            parent = succParent;
            current = successor;

        }

        // 3) Node with at most one child: splice it out
        Node replacement = (current.left != null) ? current.left : current.right;

        if (parent == null) {
            // Removing the root
            root = replacement;
        } else if (parent.left == current) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }

        numberOfEntries--;
        return removedValue; // may be null if stored value was null
    }


    @Override
    public void putAll(Map<? extends Student, ? extends Integer> map) {
        Objects.requireNonNull(map, "map");
        for (Entry<? extends Student, ? extends Integer> e : map.entrySet()) {
            Student k = Objects.requireNonNull(e.getKey(), "key");  // forbid null key
            // Value may be null
            put(k, e.getValue());
        }
    }

    @Override
    public void clear() {
        root = null;
        numberOfEntries = 0;
    }

    @Override
    public Set<Student> keySet() {
        LinkedHashSet<Student> keys = new LinkedHashSet<>(numberOfEntries);
        for (Node n : nodesInOrder()) {
            keys.add(n.key);
        }
        return keys;
    }

    @Override
    public Collection<Integer> values() {
        ArrayList<Integer> values = new ArrayList<>(numberOfEntries);
        for (Node n : nodesInOrder()) {
            values.add(n.value); // may be null
        }
        return values;
    }

    @Override
    public Set<Entry<Student, Integer>> entrySet() {
        //Ignore this for homework
        throw new UnsupportedOperationException();
    }
}
