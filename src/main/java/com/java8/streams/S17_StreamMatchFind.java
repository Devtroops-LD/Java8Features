package com.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * SNIPPET 17 - Stream Match and Find Operations
 *
 * Terminal operations for searching and testing elements in a stream:
 *  - anyMatch(predicate):  true if ANY element matches
 *  - allMatch(predicate):  true if ALL elements match
 *  - noneMatch(predicate): true if NO element matches
 *  - findFirst():          returns first element as Optional
 *  - findAny():            returns any element (faster in parallel)
 *
 * Key interview points:
 *  - Match operations are short-circuit — stop evaluating once result is known
 *  - findFirst() is deterministic; findAny() may be non-deterministic in parallel
 *  - All return Optional or boolean, never throw for empty streams
 */
public class S17_StreamMatchFind {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10, 11, 12);
        List<String>  names   = Arrays.asList("Alice", "Bob", "Charlie", "Diana");

        // ---- 1. anyMatch(): at least one element satisfies the condition ----
        boolean hasOdd = numbers.stream().anyMatch(n -> n % 2 != 0);
        System.out.println("Has any odd: " + hasOdd); // true (11 is odd)

        boolean hasNegative = numbers.stream().anyMatch(n -> n < 0);
        System.out.println("Has any negative: " + hasNegative); // false

        // ---- 2. allMatch(): every element satisfies the condition ----
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        System.out.println("\nAll positive: " + allPositive); // true

        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        System.out.println("All even:     " + allEven); // false (11 is odd)

        // ---- 3. noneMatch(): no element satisfies the condition ----
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("\nNone negative: " + noneNegative); // true

        boolean noneOver100 = numbers.stream().noneMatch(n -> n > 100);
        System.out.println("None over 100: " + noneOver100); // true

        // ---- 4. findFirst(): get the first matching element ----
        Optional<Integer> firstEven = numbers.stream()
                                             .filter(n -> n % 2 == 0)
                                             .findFirst();
        firstEven.ifPresent(n -> System.out.println("\nFirst even: " + n)); // 2

        // ---- 5. findAny(): useful in parallel streams for performance ----
        Optional<String> anyStartsWithC = names.stream()
                                               .filter(s -> s.startsWith("C"))
                                               .findAny();
        anyStartsWithC.ifPresent(s -> System.out.println("Starts with C: " + s));

        // ---- 6. findFirst() on empty stream returns empty Optional (no NPE) ----
        Optional<Integer> notFound = numbers.stream()
                                            .filter(n -> n > 1000)
                                            .findFirst();
        System.out.println("\nFound over 1000: " + notFound.isPresent()); // false

        // ---- 7. Short-circuit behavior demonstration ----
        System.out.println("\n=== Short-circuit demo ===");
        boolean found = numbers.stream()
            .map(n -> {
                System.out.println("  Processing: " + n);
                return n;
            })
            .anyMatch(n -> n > 5); // stops as soon as 6 is found
        System.out.println("Found > 5: " + found);

        // ---- 8. Practical: check if a username already exists ----
        List<String> existingUsers = Arrays.asList("admin", "alice", "bob", "charlie");
        String newUser = "alice";
        boolean userExists = existingUsers.stream().anyMatch(u -> u.equals(newUser));
        System.out.println("\nUser '" + newUser + "' exists: " + userExists);
    }
}
