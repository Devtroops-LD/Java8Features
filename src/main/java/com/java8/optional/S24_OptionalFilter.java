package com.java8.optional;

import java.util.Optional;

/**
 * SNIPPET 24 - Optional filter()
 *
 * filter() tests the contained value against a Predicate.
 * If the value is present AND matches, the Optional is returned as-is.
 * If empty OR value doesn't match, an empty Optional is returned.
 *
 * Key interview points:
 *  - filter() is a conditional gate — it doesn't transform, just decides to keep or discard
 *  - filter() on an empty Optional always returns empty (no NPE)
 *  - Combine with map/flatMap for full validation pipelines
 *  - A practical pattern: validate input before processing
 */
public class S24_OptionalFilter {

    public static void main(String[] args) {

        // ---- 1. filter(): keep value only if condition is met ----
        Optional<String> email = Optional.of("alice@example.com");

        Optional<String> validEmail = email.filter(e -> e.contains("@"));
        System.out.println("Valid email: " + validEmail); // Optional[alice@example.com]

        Optional<String> invalidEmail = Optional.of("not-an-email")
                                                .filter(e -> e.contains("@"));
        System.out.println("Invalid email: " + invalidEmail); // Optional.empty

        // ---- 2. filter() on empty Optional stays empty ----
        Optional<String> filtered = Optional.<String>empty().filter(s -> s.length() > 0);
        System.out.println("Filtered empty: " + filtered); // Optional.empty

        // ---- 3. filter() for range validation ----
        Optional<Integer> age = Optional.of(25);
        Optional<Integer> validAge = age.filter(a -> a >= 18 && a <= 65);
        System.out.println("\nAge 25 valid (18-65): " + validAge.isPresent()); // true

        Optional<Integer> tooYoung = Optional.of(15).filter(a -> a >= 18);
        System.out.println("Age 15 valid (18+):   " + tooYoung.isPresent());  // false

        // ---- 4. Chaining filter + map ----
        String result = Optional.of("  JAVA8  ")
                                .map(String::trim)                         // "JAVA8"
                                .filter(s -> s.length() > 3)              // passes (length 5)
                                .map(String::toLowerCase)                  // "java8"
                                .orElse("invalid");
        System.out.println("\nFilter + map chain: " + result); // java8

        // ---- 5. Practical: password validation pipeline ----
        System.out.println("\n=== Password Validation ===");
        String[] passwords = {"", "pass", "Secure@123", "short1", "NoSpecialChar1"};
        for (String pw : passwords) {
            String status = Optional.of(pw)
                .filter(p -> p.length() >= 8)           // at least 8 chars
                .filter(p -> p.matches(".*[A-Z].*"))    // at least one uppercase
                .filter(p -> p.matches(".*[0-9].*"))    // at least one digit
                .filter(p -> p.matches(".*[^a-zA-Z0-9].*")) // at least one special char
                .map(p -> "VALID")
                .orElse("INVALID");
            System.out.printf("  %-20s -> %s%n", "\"" + pw + "\"", status);
        }

        // ---- 6. filter() to guard against blank strings ----
        Optional<String> configValue = Optional.ofNullable(System.getenv("APP_ENV"));
        String env = configValue
            .filter(s -> !s.isBlank()) // treat blank as missing
            .orElse("development");
        System.out.println("\nEnvironment: " + env);
    }
}
