package com.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * SNIPPET 14 - Stream flatMap() Operation
 *
 * flatMap() is used to flatten nested structures. It maps each element
 * to a stream and then flattens all those streams into a single stream.
 *
 * Key interview points:
 *  - map() produces Stream<Stream<T>>; flatMap() produces Stream<T> (flattened)
 *  - Essential for working with nested collections (List<List<T>>)
 *  - flatMapToInt/Long/Double returns primitive streams after flattening
 *  - Common interview question: "what is the difference between map and flatMap?"
 */
public class S14_StreamFlatMap {

    public static void main(String[] args) {

        // ---- 1. The problem: map() on nested list gives Stream<List<String>> ----
        List<List<String>> nested = Arrays.asList(
            Arrays.asList("Java", "Kotlin"),
            Arrays.asList("Python", "Ruby"),
            Arrays.asList("Go", "Rust")
        );

        System.out.println("=== map() result (nested streams) ===");
        // This gives us Stream<List<String>>, not what we want
        Stream<List<String>> mapped = nested.stream().map(list -> list);
        System.out.println("Stream type: " + mapped.getClass().getSimpleName());

        // ---- 2. flatMap() flattens Stream<List<String>> into Stream<String> ----
        System.out.println("\n=== flatMap() result (flat stream) ===");
        List<String> flat = nested.stream()
                                  .flatMap(List::stream) // flatten each sub-list
                                  .collect(Collectors.toList());
        System.out.println(flat);

        // ---- 3. flatMap() for splitting sentences into words ----
        List<String> sentences = Arrays.asList(
            "Java 8 is great",
            "Streams are powerful",
            "Lambda rocks"
        );

        List<String> words = sentences.stream()
                                      .flatMap(s -> Arrays.stream(s.split(" ")))
                                      .collect(Collectors.toList());
        System.out.println("\n=== Words from sentences ===");
        System.out.println(words);

        // ---- 4. flatMap() + distinct() to find unique words ----
        long uniqueWordCount = sentences.stream()
                                        .flatMap(s -> Arrays.stream(s.split(" ")))
                                        .distinct()
                                        .count();
        System.out.println("\nUnique word count: " + uniqueWordCount);

        // ---- 5. flatMap() on objects with list fields ----
        List<Department> departments = Arrays.asList(
            new Department("Engineering", Arrays.asList("Alice", "Bob", "Charlie")),
            new Department("Marketing",   Arrays.asList("Diana", "Eve")),
            new Department("HR",          Arrays.asList("Frank"))
        );

        System.out.println("\n=== All employees (flatMap on objects) ===");
        departments.stream()
                   .flatMap(dept -> dept.employees.stream())
                   .forEach(System.out::println);

        // ---- 6. flatMapToInt() — flatten and sum integers ----
        List<int[]> arrayList = Arrays.asList(
            new int[]{1, 2, 3},
            new int[]{4, 5},
            new int[]{6, 7, 8, 9}
        );
        int totalSum = arrayList.stream()
                                .flatMapToInt(Arrays::stream)
                                .sum();
        System.out.println("\nSum of all ints (flatMapToInt): " + totalSum); // 45
    }

    static class Department {
        String name;
        List<String> employees;
        Department(String name, List<String> employees) {
            this.name = name; this.employees = employees;
        }
    }
}
