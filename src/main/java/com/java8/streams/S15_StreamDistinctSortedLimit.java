package com.java8.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SNIPPET 15 - Stream distinct(), sorted(), limit(), skip()
 *
 * These intermediate operations shape the stream elements:
 *  - distinct(): removes duplicate elements (uses equals/hashCode)
 *  - sorted():   natural order or custom Comparator
 *  - limit(n):   take the first n elements (short-circuits)
 *  - skip(n):    discard the first n elements
 *
 * Key interview points:
 *  - distinct() is stateful — it tracks seen elements
 *  - sorted() requires seeing all elements before proceeding (stateful)
 *  - limit() and skip() combine to implement pagination
 *  - limit() can short-circuit infinite streams
 */
public class S15_StreamDistinctSortedLimit {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 3, 1, 5, 8, 3, 9, 1, 7, 2);

        // ---- 1. distinct(): remove duplicates ----
        System.out.print("distinct(): ");
        numbers.stream()
               .distinct()
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 2. sorted(): natural (ascending) order ----
        System.out.print("sorted():   ");
        numbers.stream()
               .sorted()
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 3. sorted(Comparator): descending order ----
        System.out.print("sorted DESC:");
        numbers.stream()
               .sorted(Comparator.reverseOrder())
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 4. limit(n): take only first n elements ----
        System.out.print("limit(4):   ");
        numbers.stream()
               .sorted()
               .limit(4)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 5. skip(n): skip the first n elements ----
        System.out.print("skip(6):    ");
        numbers.stream()
               .sorted()
               .skip(6)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---- 6. Pagination with skip + limit ----
        List<String> items = Arrays.asList("A","B","C","D","E","F","G","H","I","J");
        int pageSize = 3;
        for (int page = 0; page * pageSize < items.size(); page++) {
            int pageNum = page;
            List<String> pageContent = items.stream()
                                            .skip((long) pageNum * pageSize)
                                            .limit(pageSize)
                                            .collect(Collectors.toList());
            System.out.println("Page " + (page + 1) + ": " + pageContent);
        }

        // ---- 7. distinct + sorted + limit: top 3 unique values ----
        List<Integer> top3Unique = numbers.stream()
                                          .distinct()
                                          .sorted(Comparator.reverseOrder())
                                          .limit(3)
                                          .collect(Collectors.toList());
        System.out.println("\nTop 3 unique values: " + top3Unique);

        // ---- 8. limit on an infinite stream ----
        System.out.print("\nFirst 5 Fibonacci: ");
        Stream_Fibonacci.fibStream()
                        .limit(5)
                        .forEach(n -> System.out.print(n + " "));
        System.out.println();
    }

    // Helper: Fibonacci infinite stream using iterate (Java 9 syntax compatible in 8 via array trick)
    static class Stream_Fibonacci {
        static java.util.stream.Stream<Long> fibStream() {
            return java.util.stream.Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                                         .map(f -> f[0]);
        }
    }
}
