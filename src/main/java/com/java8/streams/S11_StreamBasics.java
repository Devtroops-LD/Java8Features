package com.java8.streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * SNIPPET 11 - Stream API Basics: Creating Streams
 *
 * A Stream is a sequence of elements supporting sequential and parallel
 * aggregate operations. Streams are lazy — intermediate operations are not
 * executed until a terminal operation is invoked.
 *
 * Key interview points:
 *  - Streams do NOT store data; they compute on demand
 *  - A stream can only be consumed ONCE — reuse requires creating a new stream
 *  - Three types of operations: source, intermediate (lazy), terminal (eager)
 *  - Stream.of(), Arrays.stream(), Collection.stream() are common sources
 */
public class S11_StreamBasics {

    public static void main(String[] args) {

        // ---- 1. Stream.of() — create from values ----
        Stream<String> streamOf = Stream.of("Java", "Python", "Go");
        streamOf.forEach(System.out::println);

        // ---- 2. Collection.stream() — most common source ----
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        list.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 3. Arrays.stream() — from an array ----
        int[] arr = {10, 20, 30, 40, 50};
        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 4. Stream.empty() — an empty stream ----
        Stream<String> empty = Stream.empty();
        System.out.println("Empty stream count: " + empty.count()); // 0

        // ---- 5. Stream.builder() — dynamically build a stream ----
        Stream.Builder<String> builder = Stream.builder();
        builder.add("First");
        builder.add("Second");
        if (true) builder.add("Third"); // conditionally add
        builder.build().forEach(System.out::println);

        // ---- 6. IntStream.range() and rangeClosed() — numeric ranges ----
        System.out.print("range(1,5):       ");
        IntStream.range(1, 5).forEach(n -> System.out.print(n + " ")); // 1 2 3 4
        System.out.println();

        System.out.print("rangeClosed(1,5): ");
        IntStream.rangeClosed(1, 5).forEach(n -> System.out.print(n + " ")); // 1 2 3 4 5
        System.out.println();

        // ---- 7. Stream.iterate() — infinite stream with seed and unary op ----
        System.out.print("iterate (powers of 2): ");
        Stream.iterate(1, n -> n * 2)
              .limit(8)  // MUST limit infinite streams!
              .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 8. Stream.generate() — infinite stream from a Supplier ----
        System.out.print("generate (random): ");
        Stream.generate(Math::random)
              .limit(3)
              .map(d -> String.format("%.2f", d))
              .forEach(s -> System.out.print(s + " "));
        System.out.println();

        // ---- 9. Stream from a Collection of collections (flatten later) ----
        List<List<String>> nested = Arrays.asList(
            Arrays.asList("a", "b"),
            Arrays.asList("c", "d"),
            Arrays.asList("e")
        );
        System.out.println("\nNested list element count: " +
            nested.stream().mapToLong(Collection::size).sum());
    }
}
