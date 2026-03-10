package com.java8.optional;

import java.util.Optional;

/**
 * SNIPPET 22 - Optional orElse, orElseGet, orElseThrow
 *
 * These methods provide fallback strategies when an Optional is empty,
 * and are the preferred way to unwrap Optional values.
 *
 * Key interview points:
 *  - orElse(T):           always evaluates the default value (even if present)
 *  - orElseGet(Supplier): LAZY — only evaluates the Supplier if Optional is empty
 *  - orElseThrow():       throws NoSuchElementException if empty (Java 10+)
 *  - orElseThrow(Supplier): throws a custom exception if empty
 *  - PREFER orElseGet over orElse when the default is expensive to compute
 */
public class S22_OptionalOrElse {

    // Simulate an expensive fallback operation
    static String expensiveFallback() {
        System.out.println("  [Expensive fallback executed!]");
        return "Default Value";
    }

    public static void main(String[] args) {

        Optional<String> present = Optional.of("Java8");
        Optional<String> empty   = Optional.empty();

        // ---- 1. orElse(): always evaluates default ----
        System.out.println("=== orElse() ===");
        // Even though 'present' has a value, expensiveFallback() is STILL called
        String val1 = present.orElse(expensiveFallback());
        System.out.println("present.orElse: " + val1);

        String val2 = empty.orElse("Default");
        System.out.println("empty.orElse:   " + val2);

        // ---- 2. orElseGet(): lazy — only evaluates Supplier when empty ----
        System.out.println("\n=== orElseGet() ===");
        // Supplier NOT called because 'present' has a value
        String val3 = present.orElseGet(() -> expensiveFallback());
        System.out.println("present.orElseGet: " + val3);

        // Supplier IS called because 'empty' has no value
        String val4 = empty.orElseGet(() -> expensiveFallback());
        System.out.println("empty.orElseGet:   " + val4);

        // ---- 3. orElseThrow(Supplier): throw custom exception if empty ----
        System.out.println("\n=== orElseThrow() ===");
        try {
            String val5 = present.orElseThrow(() -> new RuntimeException("Not found!"));
            System.out.println("present.orElseThrow: " + val5); // Java8

            empty.orElseThrow(() -> new IllegalArgumentException("User not found in DB"));
        } catch (IllegalArgumentException e) {
            System.out.println("empty.orElseThrow threw: " + e.getMessage());
        }

        // ---- 4. Practical use case: configuration lookup with default ----
        System.out.println("\n=== Practical: Config Lookup ===");
        Optional<String> configValue = getConfig("db.host");
        String host = configValue.orElse("localhost");
        System.out.println("DB Host: " + host);

        Optional<String> timeout = getConfig("db.timeout");
        int timeoutMs = timeout.map(Integer::parseInt).orElse(5000);
        System.out.println("DB Timeout: " + timeoutMs + "ms");

        // ---- 5. ifPresent(): execute action only if value is present ----
        System.out.println("\n=== ifPresent() ===");
        present.ifPresent(v -> System.out.println("Value exists: " + v));
        empty.ifPresent(v -> System.out.println("This should NOT print"));
        System.out.println("(no output for empty optional)");
    }

    static Optional<String> getConfig(String key) {
        java.util.Map<String, String> config = new java.util.HashMap<>();
        config.put("db.host", "prod-server-01");
        return Optional.ofNullable(config.get(key));
    }
}
