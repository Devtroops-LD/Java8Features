package com.java8.methodreferences;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 30 - Method References Summary and All Four Types
 *
 * A comprehensive side-by-side comparison of all four types of method references
 * vs their equivalent lambda expressions.
 *
 * Four types:
 *  1. Static method:           ClassName::staticMethod
 *  2. Bound instance method:   instance::instanceMethod
 *  3. Unbound instance method: ClassName::instanceMethod
 *  4. Constructor:             ClassName::new
 *
 * Key interview points:
 *  - Method references only work when the lambda just forwards arguments to a method
 *  - They produce the same bytecode as the equivalent lambda
 *  - Choose method references for readability; use lambdas for complex logic
 */
public class S30_MethodRefSummary {

    static class StringUtils {
        static String reverse(String s) {
            return new StringBuilder(s).reverse().toString();
        }
    }

    static class Counter {
        int count = 0;
        void increment(int value) { count += value; }
        int getCount() { return count; }
    }

    static class Box<T> {
        T value;
        Box(T value) { this.value = value; }
        @Override public String toString() { return "Box[" + value + "]"; }
    }

    public static void main(String[] args) {

        List<String> words = Arrays.asList("lambda", "stream", "optional", "method");

        // ============================================================
        // TYPE 1: Static Method Reference  — ClassName::staticMethod
        // ============================================================
        System.out.println("=== TYPE 1: Static Method Reference ===");
        Function<String, String> reverseLambda = s -> StringUtils.reverse(s);
        Function<String, String> reverseRef    = StringUtils::reverse;

        words.stream().map(reverseRef).forEach(System.out::println);

        // ============================================================
        // TYPE 2: Bound Instance Method — instance::method
        // ============================================================
        System.out.println("\n=== TYPE 2: Bound Instance Method ===");
        Counter counter = new Counter();
        Consumer<Integer> addLambda = value -> counter.increment(value);
        Consumer<Integer> addRef    = counter::increment; // counter is bound

        Arrays.asList(1, 5, 3, 7).forEach(addRef);
        System.out.println("Counter total: " + counter.getCount()); // 16

        // System.out::println — the classic bound instance method reference
        words.forEach(System.out::println);

        // ============================================================
        // TYPE 3: Unbound Instance Method — ClassName::instanceMethod
        // ============================================================
        System.out.println("\n=== TYPE 3: Unbound Instance Method ===");
        // The stream element itself becomes the receiver
        Function<String, Integer> lengthLambda = s -> s.length();
        Function<String, Integer> lengthRef    = String::length; // unbound

        List<Integer> lengths = words.stream().map(lengthRef).collect(Collectors.toList());
        System.out.println("Lengths: " + lengths);

        Comparator<String> compareLambda = (a, b) -> a.compareToIgnoreCase(b);
        Comparator<String> compareRef    = String::compareToIgnoreCase; // unbound

        List<String> sorted = words.stream().sorted(compareRef).collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);

        // ============================================================
        // TYPE 4: Constructor Reference — ClassName::new
        // ============================================================
        System.out.println("\n=== TYPE 4: Constructor Reference ===");
        Function<String, Box<String>> boxLambda = s -> new Box<>(s);
        Function<String, Box<String>> boxRef    = Box::new; // constructor ref

        List<Box<String>> boxes = words.stream().map(boxRef).collect(Collectors.toList());
        boxes.forEach(System.out::println);

        // ============================================================
        // SUMMARY TABLE printed at runtime
        // ============================================================
        System.out.println("\n=== Method Reference Summary ===");
        System.out.println("Type 1 (Static):     ClassName::staticMethod  | e.g. Math::abs");
        System.out.println("Type 2 (Bound):      obj::instanceMethod      | e.g. System.out::println");
        System.out.println("Type 3 (Unbound):    ClassName::instanceMethod | e.g. String::length");
        System.out.println("Type 4 (Constructor):ClassName::new           | e.g. ArrayList::new");
    }
}
