package com.java8.streams;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * SNIPPET 18 - Numeric Streams: IntStream, LongStream, DoubleStream
 *
 * Java 8 provides primitive specializations to avoid boxing/unboxing overhead:
 *  - IntStream, LongStream, DoubleStream
 *
 * Key interview points:
 *  - Primitive streams have sum(), min(), max(), average(), count() built in
 *  - summaryStatistics() returns min/max/sum/avg/count in one shot
 *  - mapToInt/Long/Double converts Object stream to primitive stream
 *  - boxed() converts primitive stream back to Stream<Integer/Long/Double>
 *  - asLongStream() / asDoubleStream() widen primitive type
 */
public class S18_StreamNumericOperations {

    public static void main(String[] args) {

        // ---- 1. IntStream.range() and basic aggregations ----
        IntStream range = IntStream.rangeClosed(1, 10);
        System.out.println("Sum 1..10:  " + IntStream.rangeClosed(1, 10).sum());
        System.out.println("Max 1..10:  " + IntStream.rangeClosed(1, 10).max().getAsInt());
        System.out.println("Min 1..10:  " + IntStream.rangeClosed(1, 10).min().getAsInt());
        System.out.println("Count 1..10:" + IntStream.rangeClosed(1, 10).count());

        OptionalDouble avg = IntStream.rangeClosed(1, 10).average();
        System.out.println("Avg 1..10:  " + avg.getAsDouble()); // 5.5

        // ---- 2. summaryStatistics() — all aggregates at once ----
        IntSummaryStatistics stats = IntStream.of(4, 2, 9, 1, 7, 5).summaryStatistics();
        System.out.println("\nSummary Stats:");
        System.out.println("  Count: " + stats.getCount());
        System.out.println("  Sum:   " + stats.getSum());
        System.out.println("  Min:   " + stats.getMin());
        System.out.println("  Max:   " + stats.getMax());
        System.out.println("  Avg:   " + stats.getAverage());

        // ---- 3. mapToInt() — convert object stream to IntStream ----
        List<String> words = Arrays.asList("Lambda", "Stream", "Optional", "Default");
        int totalLength = words.stream()
                               .mapToInt(String::length)
                               .sum();
        System.out.println("\nTotal length of all words: " + totalLength);

        OptionalInt maxLength = words.stream()
                                     .mapToInt(String::length)
                                     .max();
        System.out.println("Max word length: " + maxLength.getAsInt());

        // ---- 4. boxed() — convert primitive stream to Object stream ----
        List<Integer> boxedList = IntStream.rangeClosed(1, 5)
                                           .boxed()
                                           .collect(java.util.stream.Collectors.toList());
        System.out.println("\nBoxed IntStream to List: " + boxedList);

        // ---- 5. LongStream for large numbers (e.g., factorial) ----
        long factorial10 = LongStream.rangeClosed(1, 10)
                                     .reduce(1L, (a, b) -> a * b);
        System.out.println("\n10! = " + factorial10); // 3628800

        // ---- 6. DoubleStream for floating point calculations ----
        double[] prices = {10.5, 25.0, 15.75, 8.25, 30.0};
        DoubleStream priceStream = Arrays.stream(prices);
        System.out.println("\nTotal price: $" + Arrays.stream(prices).sum());
        System.out.println("Avg price:   $" + Arrays.stream(prices).average().getAsDouble());

        // ---- 7. IntStream to generate an array ----
        int[] squaresArray = IntStream.rangeClosed(1, 5)
                                      .map(n -> n * n)
                                      .toArray();
        System.out.println("\nSquares: " + Arrays.toString(squaresArray));

        // ---- 8. asLongStream() — widening conversion ----
        long sumAsLong = IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE)
                                  .asLongStream()  // prevents overflow
                                  .sum();
        System.out.println("\nSum of two MAX_INT as long: " + sumAsLong);
    }
}
