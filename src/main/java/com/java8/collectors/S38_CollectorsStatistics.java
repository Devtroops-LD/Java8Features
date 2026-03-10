package com.java8.collectors;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 38 - Collectors Statistics: counting, summing, averaging, summarizing
 *
 * Java 8 provides built-in statistical collectors for numeric data,
 * making it easy to aggregate without manual reduce() calls.
 *
 * Key interview points:
 *  - counting()        → Long (number of elements)
 *  - summingInt/Long/Double(mapper) → sum of mapped values
 *  - averagingInt/Long/Double(mapper) → average of mapped values
 *  - summarizingInt/Long/Double → all stats in one XxxSummaryStatistics object
 *  - minBy/maxBy(Comparator) → Optional<T> min or max element
 */
public class S38_CollectorsStatistics {

    static class Order {
        String id;
        String customer;
        double amount;
        Order(String id, String customer, double amount) {
            this.id = id; this.customer = customer; this.amount = amount;
        }
        @Override public String toString() { return id + "($" + amount + ")"; }
    }

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order("ORD-001", "Alice",   250.00),
            new Order("ORD-002", "Bob",    1500.00),
            new Order("ORD-003", "Alice",   89.99),
            new Order("ORD-004", "Charlie", 750.00),
            new Order("ORD-005", "Bob",     320.00),
            new Order("ORD-006", "Alice",  1200.00)
        );

        // ---- 1. counting(): total number of orders ----
        long totalOrders = orders.stream().collect(Collectors.counting());
        System.out.println("Total orders:    " + totalOrders);

        // ---- 2. summingDouble(): total revenue ----
        double totalRevenue = orders.stream()
                                    .collect(Collectors.summingDouble(o -> o.amount));
        System.out.printf("Total revenue:   $%.2f%n", totalRevenue);

        // ---- 3. averagingDouble(): average order value ----
        double avgOrder = orders.stream()
                                .collect(Collectors.averagingDouble(o -> o.amount));
        System.out.printf("Average order:   $%.2f%n", avgOrder);

        // ---- 4. summarizingDouble(): all stats at once ----
        DoubleSummaryStatistics stats = orders.stream()
            .collect(Collectors.summarizingDouble(o -> o.amount));
        System.out.println("\n=== Order Amount Statistics ===");
        System.out.println("Count:   " + stats.getCount());
        System.out.printf("Sum:     $%.2f%n", stats.getSum());
        System.out.printf("Min:     $%.2f%n", stats.getMin());
        System.out.printf("Max:     $%.2f%n", stats.getMax());
        System.out.printf("Average: $%.2f%n", stats.getAverage());

        // ---- 5. minBy() and maxBy(): find smallest/largest ----
        Optional<Order> minOrder = orders.stream()
            .collect(Collectors.minBy(Comparator.comparingDouble(o -> o.amount)));
        Optional<Order> maxOrder = orders.stream()
            .collect(Collectors.maxBy(Comparator.comparingDouble(o -> o.amount)));

        System.out.println("\nSmallest order: " + minOrder.map(o -> o.toString()).orElse("none"));
        System.out.println("Largest order:  " + maxOrder.map(o -> o.toString()).orElse("none"));

        // ---- 6. Combining: count + revenue per customer ----
        System.out.println("\n=== Stats per Customer ===");
        orders.stream()
              .collect(Collectors.groupingBy(
                  o -> o.customer,
                  Collectors.summarizingDouble(o -> o.amount)
              ))
              .forEach((customer, s) ->
                  System.out.printf("%-10s count=%-2d total=$%.2f avg=$%.2f%n",
                      customer, s.getCount(), s.getSum(), s.getAverage()));

        // ---- 7. IntSummaryStatistics from a list of integers ----
        List<Integer> scores = Arrays.asList(85, 92, 78, 96, 70, 88, 95);
        IntSummaryStatistics scoreStats = scores.stream()
                                                .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("\n=== Score Statistics ===");
        System.out.println("Count: " + scoreStats.getCount());
        System.out.println("Sum:   " + scoreStats.getSum());
        System.out.println("Min:   " + scoreStats.getMin());
        System.out.println("Max:   " + scoreStats.getMax());
        System.out.printf("Avg:   %.1f%n", scoreStats.getAverage());
    }
}
