package com.java8.lambdas;

import java.util.Arrays;
import java.util.List;

/**
 * SNIPPET 02 - Lambda Expressions with Collections
 *
 * Java 8 added forEach() to Iterable, making it easy to iterate
 * collections with lambdas. This is one of the most common uses
 * of lambdas in everyday code.
 *
 * Key interview points:
 *  - List.forEach() accepts a Consumer<T> functional interface
 *  - Lambdas reduce boilerplate compared to for-loops or iterators
 *  - removeIf() accepts a Predicate<T> — another common lambda use case
 */
public class S02_LambdaWithCollections {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList("Java", "Python", "Kotlin", "Scala", "Go");

        // ---- 1. Iterating with forEach + lambda (replaces enhanced for-loop) ----
        System.out.println("=== forEach with lambda ===");
        languages.forEach(lang -> System.out.println(lang));

        // ---- 2. Iterating with forEach + method reference (even shorter) ----
        System.out.println("\n=== forEach with method reference ===");
        languages.forEach(System.out::println);

        // ---- 3. removeIf() — remove elements matching a predicate ----
        List<String> mutableList = new java.util.ArrayList<>(languages);
        mutableList.removeIf(lang -> lang.startsWith("K")); // removes "Kotlin"
        System.out.println("\nAfter removeIf (starts with K): " + mutableList);

        // ---- 4. replaceAll() — transform each element in-place ----
        List<String> names = new java.util.ArrayList<>(Arrays.asList("alice", "bob", "charlie"));
        names.replaceAll(name -> name.toUpperCase()); // capitalize each name
        System.out.println("\nAfter replaceAll toUpperCase: " + names);

        // ---- 5. sort() with lambda comparator ----
        List<Integer> numbers = new java.util.ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3));
        numbers.sort((a, b) -> a - b); // ascending order
        System.out.println("\nSorted ascending: " + numbers);

        numbers.sort((a, b) -> b - a); // descending order
        System.out.println("Sorted descending: " + numbers);
    }
}
