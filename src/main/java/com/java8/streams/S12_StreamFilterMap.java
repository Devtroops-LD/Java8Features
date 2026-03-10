package com.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SNIPPET 12 - Stream filter() and map() Operations
 *
 * filter() and map() are the two most frequently used intermediate operations.
 *  - filter(Predicate): keeps elements matching the condition
 *  - map(Function):     transforms each element to another type/value
 *
 * Key interview points:
 *  - Both are INTERMEDIATE (lazy) — nothing runs until a terminal op is called
 *  - map() changes the element; filter() decides which elements to keep
 *  - mapToInt/mapToLong/mapToDouble return primitive streams (avoid boxing)
 *  - peek() is like map() but for debugging — performs action without changing stream
 */
public class S12_StreamFilterMap {

    static class Product {
        String name;
        String category;
        double price;
        Product(String name, String category, double price) {
            this.name = name; this.category = category; this.price = price;
        }
        @Override public String toString() {
            return name + " ($" + price + ")";
        }
    }

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product("Laptop",   "Electronics", 1200.00),
            new Product("Phone",    "Electronics",  800.00),
            new Product("Shirt",    "Clothing",      40.00),
            new Product("Pants",    "Clothing",      60.00),
            new Product("Headphones","Electronics", 200.00),
            new Product("Jacket",   "Clothing",     150.00)
        );

        // ---- 1. filter(): keep only Electronics ----
        System.out.println("=== Electronics ===");
        products.stream()
                .filter(p -> p.category.equals("Electronics"))
                .forEach(System.out::println);

        // ---- 2. map(): extract product names ----
        System.out.println("\n=== Product Names ===");
        List<String> names = products.stream()
                                     .map(p -> p.name)
                                     .collect(Collectors.toList());
        System.out.println(names);

        // ---- 3. filter + map: names of cheap clothing (price < 100) ----
        System.out.println("\n=== Cheap Clothing Names ===");
        products.stream()
                .filter(p -> p.category.equals("Clothing"))
                .filter(p -> p.price < 100)
                .map(p -> p.name)
                .forEach(System.out::println);

        // ---- 4. mapToDouble: calculate total of electronics ----
        double electronicsTotal = products.stream()
                                          .filter(p -> p.category.equals("Electronics"))
                                          .mapToDouble(p -> p.price)
                                          .sum();
        System.out.println("\nElectronics total: $" + electronicsTotal);

        // ---- 5. map() to transform type: Product -> String description ----
        System.out.println("\n=== Descriptions ===");
        products.stream()
                .map(p -> p.name + " in " + p.category + " costs $" + p.price)
                .forEach(System.out::println);

        // ---- 6. peek() for debugging the pipeline without side effects ----
        System.out.println("\n=== Debug with peek() ===");
        List<String> result = products.stream()
            .filter(p -> p.price > 100)
            .peek(p -> System.out.println("  After filter: " + p.name))
            .map(p -> p.name.toUpperCase())
            .peek(n -> System.out.println("  After map: " + n))
            .collect(Collectors.toList());
        System.out.println("Final result: " + result);
    }
}
