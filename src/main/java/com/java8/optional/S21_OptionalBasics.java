package com.java8.optional;

import java.util.Optional;

/**
 * SNIPPET 21 - Optional<T> Basics
 *
 * Optional<T> is a container that may or may not hold a non-null value.
 * It was introduced to reduce NullPointerExceptions and make null-handling explicit.
 *
 * Key interview points:
 *  - Optional.of(value):        creates Optional, throws NPE if value is null
 *  - Optional.ofNullable(value): creates Optional, allows null (returns empty)
 *  - Optional.empty():          creates an empty Optional
 *  - isPresent() / isEmpty() (Java 11): check if value exists
 *  - get(): retrieves value — throws NoSuchElementException if empty (avoid calling blindly)
 *  - NEVER use Optional as a field or method parameter — only as a return type
 */
public class S21_OptionalBasics {

    // Simulates a method that might return null (pre-Java 8 style)
    static String findUserById_old(int id) {
        return id == 1 ? "Alice" : null;
    }

    // Java 8 style: return Optional to make nullability explicit
    static Optional<String> findUserById(int id) {
        String user = id == 1 ? "Alice" : null;
        return Optional.ofNullable(user); // wraps null safely
    }

    public static void main(String[] args) {

        // ---- 1. Optional.of() — non-null value ----
        Optional<String> present = Optional.of("Hello");
        System.out.println("Present: " + present);          // Optional[Hello]
        System.out.println("isPresent: " + present.isPresent()); // true
        System.out.println("get():     " + present.get());       // Hello

        // ---- 2. Optional.empty() — no value ----
        Optional<String> empty = Optional.empty();
        System.out.println("\nEmpty: " + empty);              // Optional.empty
        System.out.println("isPresent: " + empty.isPresent()); // false

        // ---- 3. Optional.of(null) throws NullPointerException ----
        try {
            Optional<String> bad = Optional.of(null); // throws NPE
        } catch (NullPointerException e) {
            System.out.println("\nOptional.of(null) throws: NullPointerException");
        }

        // ---- 4. Optional.ofNullable() — safe for null values ----
        Optional<String> nullable = Optional.ofNullable(null);
        System.out.println("ofNullable(null): " + nullable); // Optional.empty

        Optional<String> nonNull = Optional.ofNullable("Java8");
        System.out.println("ofNullable(val):  " + nonNull);  // Optional[Java8]

        // ---- 5. Using Optional return type to avoid null checks ----
        System.out.println("\n=== Null-safe user lookup ===");
        Optional<String> user1 = findUserById(1);
        Optional<String> user2 = findUserById(99);

        // Safe: no NPE even if user not found
        if (user1.isPresent()) System.out.println("Found: " + user1.get());
        if (user2.isPresent()) System.out.println("Found: " + user2.get());
        else                   System.out.println("User 99 not found");

        // ---- 6. Calling get() on empty Optional throws NoSuchElementException ----
        try {
            String val = empty.get(); // dangerous — always check isPresent first
        } catch (java.util.NoSuchElementException e) {
            System.out.println("\nempty.get() throws: NoSuchElementException");
        }
    }
}
