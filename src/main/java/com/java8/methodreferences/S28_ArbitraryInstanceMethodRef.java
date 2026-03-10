package com.java8.methodreferences;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * SNIPPET 28 - Arbitrary Instance Method Reference (ClassName::instanceMethod)
 *
 * This type refers to an instance method that will be called on an ARBITRARY object
 * of the specified type. The object is the first parameter passed to the functional interface.
 *
 * Syntax: ClassName::instanceMethod
 * Equivalent lambda: (obj, args) -> obj.instanceMethod(args)
 *
 * Key interview points:
 *  - "Unbound" method reference — receiver object is the first implicit argument
 *  - Commonly used with String methods in Stream.map() and Comparator
 *  - Differs from bound: no specific instance is pre-captured
 *  - The functional interface must supply the instance as its first parameter
 */
public class S28_ArbitraryInstanceMethodRef {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("banana", "Apple", "cherry", "date", "Elderberry");

        // ---- 1. String::toUpperCase — called on each element in the stream ----
        // Lambda:              s -> s.toUpperCase()
        // Method reference:    String::toUpperCase
        List<String> upper = words.stream()
                                  .map(String::toUpperCase) // arbitrary instance method ref
                                  .collect(Collectors.toList());
        System.out.println("Uppercase: " + upper);

        // ---- 2. String::trim — trim each string ----
        List<String> padded = Arrays.asList("  Java  ", "  Python  ", "  Go  ");
        List<String> trimmed = padded.stream()
                                     .map(String::trim)
                                     .collect(Collectors.toList());
        System.out.println("Trimmed: " + trimmed);

        // ---- 3. String::length — map to lengths ----
        List<Integer> lengths = words.stream()
                                     .map(String::length)
                                     .collect(Collectors.toList());
        System.out.println("Lengths: " + lengths);

        // ---- 4. String::isEmpty — filter non-empty ----
        List<String> withBlanks = Arrays.asList("Hello", "", "World", "", "Java");
        long nonEmptyCount = withBlanks.stream()
                                       .filter(s -> !s.isEmpty()) // can't use :: with negation
                                       .count();
        System.out.println("Non-empty count: " + nonEmptyCount);

        // ---- 5. Comparator using arbitrary instance method ----
        // String::compareToIgnoreCase — s1.compareToIgnoreCase(s2)
        words.sort(String::compareToIgnoreCase);
        System.out.println("\nSorted (case-insensitive): " + words);

        // ---- 6. BiFunction using arbitrary instance method ----
        // String::contains(CharSequence) — first arg is the instance, second is the param
        BiFunction<String, String, Boolean> contains = String::contains;
        System.out.println("\n'Java8 Streams' contains 'Streams': " +
                           contains.apply("Java8 Streams", "Streams")); // true

        // ---- 7. Function wrapping an instance method ----
        Function<String, String> toLowerCase = String::toLowerCase;
        String result = toLowerCase.apply("HELLO JAVA 8");
        System.out.println("toLower: " + result);

        // ---- 8. Custom class arbitrary method reference ----
        List<Employee> employees = Arrays.asList(
            new Employee("Charlie", 85000),
            new Employee("Alice",   95000),
            new Employee("Bob",     75000)
        );
        // Employee::getName returns name — arbitrary instance method
        employees.stream()
                 .map(Employee::getName)
                 .sorted()
                 .forEach(System.out::println);
    }

    static class Employee {
        private String name;
        private int salary;
        Employee(String name, int salary) { this.name = name; this.salary = salary; }
        String getName() { return name; }
        int getSalary() { return salary; }
    }
}
