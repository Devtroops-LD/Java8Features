package com.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * SNIPPET 13 - Stream reduce() Operation
 *
 * reduce() is a terminal operation that combines stream elements into a
 * single result using a BinaryOperator. It generalizes operations like
 * sum, product, max, min, and string concatenation.
 *
 * Key interview points:
 *  - reduce(identity, BinaryOperator) — always returns T (identity is the default)
 *  - reduce(BinaryOperator) — returns Optional<T> (stream could be empty)
 *  - reduce(identity, BiFunction, BinaryOperator) — for parallel streams with type change
 *  - For numeric sums prefer mapToInt().sum() over reduce (cleaner and faster)
 */
public class S13_StreamReduce {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // ---- 1. Sum using reduce with identity ----
        int sum = numbers.stream()
                         .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum); // 15

        // ---- 2. Sum using method reference (cleaner) ----
        int sumRef = numbers.stream()
                            .reduce(0, Integer::sum);
        System.out.println("Sum (method ref): " + sumRef); // 15

        // ---- 3. Product using reduce ----
        int product = numbers.stream()
                             .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product); // 120

        // ---- 4. Max using reduce (returns Optional — stream might be empty) ----
        Optional<Integer> max = numbers.stream()
                                       .reduce((a, b) -> a > b ? a : b);
        max.ifPresent(m -> System.out.println("Max: " + m)); // 5

        // ---- 5. Min using reduce ----
        Optional<Integer> min = numbers.stream()
                                       .reduce(Integer::min);
        min.ifPresent(m -> System.out.println("Min: " + m)); // 1

        // ---- 6. String concatenation using reduce ----
        List<String> words = Arrays.asList("Java", "8", "Streams", "are", "powerful");
        String sentence = words.stream()
                               .reduce("", (a, b) -> a.isEmpty() ? b : a + " " + b);
        System.out.println("Sentence: " + sentence);

        // ---- 7. reduce on an empty stream returns identity (not Optional) ----
        int emptySum = Arrays.asList(new Integer[0])
                             .stream()
                             .reduce(0, Integer::sum);
        System.out.println("Empty stream sum: " + emptySum); // 0

        // ---- 8. Count characters across all words using reduce ----
        int totalChars = words.stream()
                              .reduce(0,
                                      (count, word) -> count + word.length(),
                                      Integer::sum); // combiner for parallel
        System.out.println("Total characters: " + totalChars);

        // ---- 9. Find longest string using reduce ----
        Optional<String> longest = words.stream()
                                        .reduce((a, b) -> a.length() >= b.length() ? a : b);
        longest.ifPresent(l -> System.out.println("Longest word: " + l));

        // ---- 10. Running sum (using a list of running totals) ----
        System.out.print("Running totals: ");
        numbers.stream()
               .reduce(0, (acc, n) -> { System.out.print(acc + n + " "); return acc + n; });
        System.out.println();
    }
}
