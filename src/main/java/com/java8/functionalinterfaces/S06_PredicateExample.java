package com.java8.functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * SNIPPET 06 - Predicate<T> Functional Interface
 *
 * Predicate<T> represents a boolean-valued function of one argument.
 * Abstract method: boolean test(T t)
 *
 * Key interview points:
 *  - Used for filtering, matching, and conditional logic
 *  - Default methods: and(), or(), negate()
 *  - Static method: not() (Java 11+), isEqual()
 *  - Commonly used with Stream.filter() and Collection.removeIf()
 */
public class S06_PredicateExample {

    public static void main(String[] args) {

        // ---- 1. Basic Predicate: test a single condition ----
        Predicate<String> isLongWord = word -> word.length() > 5;
        System.out.println("'Lambda' is long: " + isLongWord.test("Lambda")); // true
        System.out.println("'Java' is long:   " + isLongWord.test("Java"));   // false

        // ---- 2. Predicate with Stream.filter() ----
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Predicate<Integer> isEven = n -> n % 2 == 0;
        List<Integer> evens = numbers.stream()
                                     .filter(isEven)
                                     .collect(Collectors.toList());
        System.out.println("\nEven numbers: " + evens);

        // ---- 3. Composing predicates with and() ----
        Predicate<Integer> isGreaterThan5 = n -> n > 5;
        List<Integer> evenAndGt5 = numbers.stream()
                                          .filter(isEven.and(isGreaterThan5))
                                          .collect(Collectors.toList());
        System.out.println("Even AND > 5: " + evenAndGt5);

        // ---- 4. Composing predicates with or() ----
        Predicate<Integer> isLessThan3 = n -> n < 3;
        List<Integer> evenOrLt3 = numbers.stream()
                                         .filter(isEven.or(isLessThan3))
                                         .collect(Collectors.toList());
        System.out.println("Even OR < 3:  " + evenOrLt3);

        // ---- 5. Using negate() to invert a predicate ----
        Predicate<Integer> isOdd = isEven.negate();
        List<Integer> odds = numbers.stream()
                                    .filter(isOdd)
                                    .collect(Collectors.toList());
        System.out.println("Odd numbers:  " + odds);

        // ---- 6. Passing Predicate as a method parameter (reusable filter) ----
        System.out.println("\nStrings starting with 'J': ");
        filterAndPrint(Arrays.asList("Java", "Python", "JavaScript", "Go", "Julia"),
                       s -> s.startsWith("J"));
    }

    // Reusable method that accepts a Predicate — great interview pattern
    static void filterAndPrint(List<String> list, Predicate<String> condition) {
        list.stream()
            .filter(condition)
            .forEach(System.out::println);
    }
}
