package com.java8.streams;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 16 - Stream collect() — Collecting to Collections
 *
 * collect() is a mutable reduction terminal operation. It gathers stream
 * elements into a collection or other result container using a Collector.
 *
 * Key interview points:
 *  - toList(), toSet(), toMap() are the most common collectors
 *  - toMap() throws IllegalStateException on duplicate keys — use merge function to handle
 *  - toUnmodifiableList/Set/Map (Java 10+) vs Collections.unmodifiableList()
 *  - LinkedHashMap preserves insertion order; toMap uses HashMap by default
 */
public class S16_StreamCollect {

    static class Student {
        String name;
        int grade;
        Student(String name, int grade) { this.name = name; this.grade = grade; }
    }

    public static void main(String[] args) {

        List<String> languages = Arrays.asList("Java", "Python", "Go", "Java", "Kotlin", "Go");

        // ---- 1. collect to List (preserves order, allows duplicates) ----
        List<String> asList = languages.stream().collect(Collectors.toList());
        System.out.println("toList:  " + asList);

        // ---- 2. collect to Set (no duplicates, unordered) ----
        Set<String> asSet = languages.stream().collect(Collectors.toSet());
        System.out.println("toSet:   " + asSet);

        // ---- 3. collect to a specific collection type ----
        LinkedList<String> linkedList = languages.stream()
                                                 .collect(Collectors.toCollection(LinkedList::new));
        System.out.println("LinkedList: " + linkedList);

        TreeSet<String> sorted = languages.stream()
                                          .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("TreeSet (sorted): " + sorted);

        // ---- 4. collect to Map ----
        List<Student> students = Arrays.asList(
            new Student("Alice", 90),
            new Student("Bob",   75),
            new Student("Charlie", 88)
        );

        // Key: name, Value: grade
        Map<String, Integer> gradeMap = students.stream()
                                                .collect(Collectors.toMap(
                                                    s -> s.name,  // key extractor
                                                    s -> s.grade  // value extractor
                                                ));
        System.out.println("\nGrade map: " + gradeMap);

        // ---- 5. toMap with merge function — handles duplicate keys ----
        List<String> withDups = Arrays.asList("apple", "banana", "avocado", "blueberry", "cherry");
        // Group by first letter, concat names on collision
        Map<Character, String> byFirstLetter = withDups.stream()
            .collect(Collectors.toMap(
                s -> s.charAt(0),         // key: first letter
                s -> s,                    // value: the word
                (existing, newVal) -> existing + ", " + newVal  // merge on duplicate key
            ));
        System.out.println("\nBy first letter: " + byFirstLetter);

        // ---- 6. toMap with custom Map implementation (LinkedHashMap) ----
        Map<String, Integer> orderedMap = students.stream()
            .collect(Collectors.toMap(
                s -> s.name,
                s -> s.grade,
                (e, n) -> e,           // keep existing on duplicate
                LinkedHashMap::new     // use LinkedHashMap to preserve order
            ));
        System.out.println("Ordered map: " + orderedMap);
    }
}
