package com.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * SNIPPET 19 - Parallel Streams
 *
 * Parallel streams divide work across multiple threads (ForkJoinPool by default),
 * enabling automatic multi-core parallelism for CPU-bound tasks.
 *
 * Key interview points:
 *  - parallelStream() on a collection or .parallel() on a stream enables parallel execution
 *  - Order is NOT guaranteed in parallel streams unless using forEachOrdered()
 *  - Parallel streams use the common ForkJoinPool (Runtime.availableProcessors threads)
 *  - NOT always faster — overhead of splitting/merging can hurt small datasets
 *  - Avoid shared mutable state in parallel streams (race conditions)
 *  - Best suited for: large datasets, CPU-bound, stateless, independent operations
 */
public class S19_ParallelStreams {

    public static void main(String[] args) {

        // ---- 1. Sequential vs Parallel: sum 1..10,000,000 ----
        long start, end;

        start = System.currentTimeMillis();
        long seqSum = LongStream.rangeClosed(1, 10_000_000).sum();
        end = System.currentTimeMillis();
        System.out.println("Sequential sum: " + seqSum + " | Time: " + (end - start) + "ms");

        start = System.currentTimeMillis();
        long parSum = LongStream.rangeClosed(1, 10_000_000).parallel().sum();
        end = System.currentTimeMillis();
        System.out.println("Parallel sum:   " + parSum + " | Time: " + (end - start) + "ms");

        // ---- 2. parallelStream() on a Collection ----
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("\n=== parallelStream() forEach (unordered) ===");
        numbers.parallelStream()
               .forEach(n -> System.out.print(n + " ")); // order NOT guaranteed
        System.out.println();

        // ---- 3. forEachOrdered() preserves encounter order in parallel ----
        System.out.println("\n=== parallelStream() forEachOrdered ===");
        numbers.parallelStream()
               .forEachOrdered(n -> System.out.print(n + " ")); // order guaranteed
        System.out.println();

        // ---- 4. Collecting from parallel stream (thread-safe via Collectors) ----
        List<Integer> doubled = numbers.parallelStream()
                                       .map(n -> n * 2)
                                       .collect(Collectors.toList()); // Collectors are thread-safe
        System.out.println("\nDoubled (parallel collect): " + doubled);

        // ---- 5. WARNING: Avoid shared mutable state in parallel streams ----
        // BAD EXAMPLE — race condition (do NOT do this):
        AtomicInteger badCount = new AtomicInteger(0);
        numbers.parallelStream().forEach(n -> badCount.incrementAndGet()); // AtomicInteger is ok here
        System.out.println("\nAtomic count (safe): " + badCount.get());

        // CORRECT approach: use reduce or count()
        long count = numbers.parallelStream().filter(n -> n % 2 == 0).count();
        System.out.println("Even count (safe reduce): " + count);

        // ---- 6. Convert parallel back to sequential ----
        List<String> result = numbers.parallelStream()
                                     .map(n -> "item-" + n)
                                     .sequential() // switch back to sequential
                                     .collect(Collectors.toList());
        System.out.println("\nSequential after parallel: " + result);

        // ---- 7. Available processors (thread pool size hint) ----
        System.out.println("\nAvailable processors: " + Runtime.getRuntime().availableProcessors());
    }
}
