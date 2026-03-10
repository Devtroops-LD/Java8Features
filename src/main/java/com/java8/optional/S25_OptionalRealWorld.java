package com.java8.optional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 25 - Optional Real-World Patterns and Anti-Patterns
 *
 * This snippet covers practical usage of Optional in service layers,
 * common patterns, and things to AVOID.
 *
 * Key interview points:
 *  - Optional is designed as a return type to signal "might not have a value"
 *  - DO NOT use Optional as a field type or method parameter
 *  - DO NOT call get() without isPresent() check (defeats the purpose)
 *  - Optional is not serializable — avoid in domain/entity classes
 *  - Stream.flatMap + Optional.stream() (Java 9+) for filtering Optional values
 */
public class S25_OptionalRealWorld {

    // ---- Domain objects ----
    static class Product {
        int id; String name; Double discount;
        Product(int id, String name, Double discount) {
            this.id = id; this.name = name; this.discount = discount;
        }
    }

    // ---- Repository layer — returns Optional ----
    static Optional<Product> findProductById(int id) {
        Map<Integer, Product> db = new HashMap<>();
        db.put(1, new Product(1, "Laptop",  0.10));
        db.put(2, new Product(2, "Phone",   null));  // no discount
        db.put(3, new Product(3, "Tablet",  0.05));
        return Optional.ofNullable(db.get(id));
    }

    // ---- Service layer — uses Optional fluently ----
    static double getFinalPrice(int productId, double basePrice) {
        return findProductById(productId)
            .map(p -> p.discount)           // Optional<Double> (could be null discount)
            .filter(Objects::nonNull)       // discard null discounts
            .map(d -> basePrice * (1 - d))  // apply discount
            .orElse(basePrice);             // no product or no discount = full price
    }

    public static void main(String[] args) {

        // ---- 1. Fluent service call ----
        System.out.println("=== Final Prices ===");
        System.out.println("Product 1 (10% off): $" + getFinalPrice(1, 1000.0)); // 900.0
        System.out.println("Product 2 (no disc): $" + getFinalPrice(2, 800.0));  // 800.0
        System.out.println("Product 99 (missing):$" + getFinalPrice(99, 500.0)); // 500.0

        // ---- 2. Optional with Stream (Java 8 compatible) ----
        List<Integer> ids = Arrays.asList(1, 99, 2, 88, 3);
        // Map each id to Optional<Product>, then filter out empty ones
        List<Product> found = ids.stream()
            .map(id -> findProductById(id))
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(Collectors.toList());
        System.out.println("\n=== Found Products ===");
        found.forEach(p -> System.out.println("  " + p.name));

        // ---- 3. Chaining Optional calls across services ----
        System.out.println("\n=== Discount Info ===");
        for (int id : new int[]{1, 2, 3}) {
            String info = findProductById(id)
                .flatMap(p -> Optional.ofNullable(p.discount))
                .map(d -> String.format("%.0f%% off", d * 100))
                .orElse("No discount");
            System.out.println("Product " + id + ": " + info);
        }

        // ---- 4. ANTI-PATTERN: using Optional like a null check (do not do this) ----
        // BAD:
        Optional<Product> opt = findProductById(1);
        if (opt.isPresent()) {
            // calling get() after isPresent() is ok but verbose
            System.out.println("\n[Verbose] " + opt.get().name);
        }
        // GOOD: use map/orElse instead
        String productName = findProductById(1).map(p -> p.name).orElse("Unknown");
        System.out.println("[Clean]   " + productName);

        // ---- 5. orElseThrow() for mandatory business rules ----
        System.out.println("\n=== orElseThrow for business rules ===");
        try {
            Product product = findProductById(999)
                .orElseThrow(() -> new NoSuchElementException("Product 999 not found in catalog"));
        } catch (NoSuchElementException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
