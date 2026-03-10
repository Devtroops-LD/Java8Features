package com.java8.collectors;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 37 - Collectors.groupingBy() with Downstream Collectors
 *
 * groupingBy() partitions stream elements by a classifier function,
 * producing a Map<Key, Collection<Value>>. Downstream collectors
 * can further aggregate the grouped values.
 *
 * Key interview points:
 *  - groupingBy(classifier) → Map<K, List<T>>
 *  - groupingBy(classifier, downstream) → Map<K, R> with custom aggregation
 *  - groupingBy(classifier, mapFactory, downstream) → custom Map type
 *  - Downstream options: counting, summingInt, averagingInt, mapping, joining, toSet
 *  - Multi-level grouping by nesting groupingBy as a downstream
 */
public class S37_CollectorsGroupingBy {

    enum Grade { A, B, C, D, F }

    static class Student {
        String name;
        Grade grade;
        String subject;
        int score;

        Student(String name, Grade grade, String subject, int score) {
            this.name = name; this.grade = grade;
            this.subject = subject; this.score = score;
        }
        @Override public String toString() { return name + "(" + score + ")"; }
    }

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student("Alice",   Grade.A, "Math",    95),
            new Student("Bob",     Grade.B, "Science", 82),
            new Student("Charlie", Grade.A, "Math",    91),
            new Student("Diana",   Grade.C, "Science", 74),
            new Student("Eve",     Grade.B, "Math",    88),
            new Student("Frank",   Grade.A, "Science", 96),
            new Student("Grace",   Grade.C, "Math",    72)
        );

        // ---- 1. groupingBy grade ----
        Map<Grade, List<Student>> byGrade = students.stream()
                                                    .collect(Collectors.groupingBy(s -> s.grade));
        System.out.println("=== By Grade ===");
        byGrade.forEach((g, s) -> System.out.println(g + ": " + s));

        // ---- 2. groupingBy + counting ----
        Map<Grade, Long> countByGrade = students.stream()
            .collect(Collectors.groupingBy(s -> s.grade, Collectors.counting()));
        System.out.println("\n=== Count by Grade ===");
        countByGrade.forEach((g, c) -> System.out.println(g + ": " + c));

        // ---- 3. groupingBy + averagingInt ----
        Map<String, Double> avgBySubject = students.stream()
            .collect(Collectors.groupingBy(s -> s.subject, Collectors.averagingInt(s -> s.score)));
        System.out.println("\n=== Avg Score by Subject ===");
        avgBySubject.forEach((sub, avg) -> System.out.printf("%s: %.1f%n", sub, avg));

        // ---- 4. groupingBy + mapping (extract only names per grade) ----
        Map<Grade, List<String>> namesByGrade = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.grade,
                Collectors.mapping(s -> s.name, Collectors.toList())
            ));
        System.out.println("\n=== Names by Grade ===");
        namesByGrade.forEach((g, names) -> System.out.println(g + ": " + names));

        // ---- 5. groupingBy + joining (names as CSV per grade) ----
        Map<Grade, String> namesCsvByGrade = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.grade,
                Collectors.mapping(s -> s.name, Collectors.joining(", "))
            ));
        System.out.println("\n=== Names CSV by Grade ===");
        namesCsvByGrade.forEach((g, csv) -> System.out.println(g + ": " + csv));

        // ---- 6. groupingBy with TreeMap (sorted keys) ----
        Map<Grade, Long> sortedCount = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.grade,
                TreeMap::new,     // custom map factory
                Collectors.counting()
            ));
        System.out.println("\n=== Sorted Grade Count ===");
        sortedCount.forEach((g, c) -> System.out.println(g + ": " + c));

        // ---- 7. Multi-level grouping: subject -> grade -> list ----
        Map<String, Map<Grade, List<Student>>> multiLevel = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.subject,
                Collectors.groupingBy(s -> s.grade)
            ));
        System.out.println("\n=== Multi-Level: Subject -> Grade -> Students ===");
        multiLevel.forEach((sub, gradeMap) -> {
            System.out.println(sub + ":");
            gradeMap.forEach((g, ss) -> System.out.println("  " + g + ": " + ss));
        });
    }
}
