package com.java8.collectors;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * SNIPPET 40 - Custom Collector using Collector.of()
 *
 * A Collector has five components:
 *  1. supplier():    creates the mutable result container
 *  2. accumulator(): folds an element into the container
 *  3. combiner():    merges two containers (used in parallel)
 *  4. finisher():    final transformation of the container
 *  5. characteristics(): hints (IDENTITY_FINISH, CONCURRENT, UNORDERED)
 *
 * Key interview points:
 *  - Collector.of() is the easiest way to create a custom collector
 *  - finisher() can transform the accumulator container to the final type
 *  - IDENTITY_FINISH means the accumulator result IS the final result (no transform)
 *  - Custom collectors are useful for domain-specific aggregations
 */
public class S40_CustomCollector {

    public static void main(String[] args) {

        // ---- 1. Custom Collector: collect to an immutable list ----
        Collector<String, List<String>, List<String>> toImmutableList =
            Collector.of(
                ArrayList::new,           // supplier: mutable accumulator
                List::add,                // accumulator: add each element
                (l1, l2) -> {             // combiner: merge for parallel
                    l1.addAll(l2);
                    return l1;
                },
                Collections::unmodifiableList // finisher: make immutable
            );

        List<String> immutable = Arrays.asList("Java", "Go", "Rust").stream()
                                                                     .collect(toImmutableList);
        System.out.println("Immutable list: " + immutable);
        try {
            immutable.add("Kotlin"); // should throw UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify: UnsupportedOperationException thrown");
        }

        // ---- 2. Custom Collector: compute product of integers ----
        Collector<Integer, int[], Integer> productCollector = Collector.of(
            () -> new int[]{1},          // accumulator starts at 1 (identity for multiplication)
            (arr, n) -> arr[0] *= n,     // multiply each element in
            (a, b) -> { a[0] *= b[0]; return a; }, // combiner
            arr -> arr[0],               // finisher: extract the product
            Collector.Characteristics.UNORDERED // multiplication is commutative
        );

        int product = Arrays.asList(1, 2, 3, 4, 5).stream().collect(productCollector);
        System.out.println("\nProduct 1*2*3*4*5: " + product); // 120

        // ---- 3. Custom Collector: top-N elements ----
        List<Integer> numbers = Arrays.asList(5, 3, 8, 1, 9, 4, 7, 2, 6);
        int N = 3;
        Collector<Integer, PriorityQueue<Integer>, List<Integer>> topN = Collector.of(
            () -> new PriorityQueue<>(N + 1),        // min-heap of size N
            (heap, n) -> {
                heap.offer(n);
                if (heap.size() > N) heap.poll();    // remove smallest if over N
            },
            (h1, h2) -> { h1.addAll(h2); while (h1.size() > N) h1.poll(); return h1; },
            heap -> {
                List<Integer> result = new ArrayList<>(heap);
                result.sort(Collections.reverseOrder()); // sort descending
                return result;
            }
        );

        List<Integer> top3 = numbers.stream().collect(topN);
        System.out.println("\nTop " + N + " numbers: " + top3); // [9, 8, 7]

        // ---- 4. Custom Collector: build a frequency map ----
        Collector<String, Map<String, Long>, Map<String, Long>> frequencyMap = Collector.of(
            HashMap::new,
            (map, word) -> map.merge(word, 1L, Long::sum),
            (m1, m2) -> { m2.forEach((k, v) -> m1.merge(k, v, Long::sum)); return m1; }
        );

        List<String> words = Arrays.asList("java", "python", "java", "go", "java", "python");
        Map<String, Long> freq = words.stream().collect(frequencyMap);
        System.out.println("\nWord frequency: " + freq);
        // Same as: words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    }
}
