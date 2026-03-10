package com.java8.functionalinterfaces;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

/**
 * SNIPPET 09 - Supplier<T> Functional Interface
 *
 * Supplier<T> represents a provider of results. It takes no arguments
 * and returns a value of type T. Used for lazy evaluation and factory patterns.
 * Abstract method: T get()
 *
 * Key interview points:
 *  - Supplier enables lazy initialization — value is only computed when needed
 *  - Used in Optional.orElseGet() (preferred over orElse() for expensive defaults)
 *  - Great for object factory patterns and memoization
 *  - No input arguments — purely a value producer
 */
public class S09_SupplierExample {

    // Simulate an expensive DB call
    static String fetchFromDatabase() {
        System.out.println("  [DB call executed]");
        return "Data from DB";
    }

    public static void main(String[] args) {

        // ---- 1. Basic Supplier: produce a value on demand ----
        Supplier<String> greeting = () -> "Hello, Java 8!";
        System.out.println(greeting.get());

        // ---- 2. Supplier for current timestamp (lazy — evaluated at call time) ----
        Supplier<LocalDateTime> now = LocalDateTime::now;
        System.out.println("Current time: " + now.get());
        // Call again — produces a new value each time
        System.out.println("Time again:   " + now.get());

        // ---- 3. Supplier for random number generation ----
        Random rng = new Random();
        Supplier<Integer> randomInt = () -> rng.nextInt(100);
        System.out.println("\nRandom values: " + randomInt.get()
                           + ", " + randomInt.get() + ", " + randomInt.get());

        // ---- 4. Lazy evaluation with Optional.orElseGet() ----
        // orElse() ALWAYS evaluates the default, even if Optional has a value
        // orElseGet() is LAZY — only calls the Supplier if Optional is empty
        Optional<String> hasValue = Optional.of("RealValue");
        Optional<String> empty    = Optional.empty();

        System.out.println("\n=== orElse vs orElseGet ===");
        // Both alternatives execute the same way here but the key difference:
        System.out.println("hasValue.orElseGet: " + hasValue.orElseGet(() -> {
            System.out.println("  [Supplier called — should NOT see this]");
            return fetchFromDatabase();
        }));
        System.out.println("empty.orElseGet: " + empty.orElseGet(() -> fetchFromDatabase()));

        // ---- 5. Supplier as a Factory (object creation) ----
        Supplier<StringBuilder> sbFactory = StringBuilder::new;
        StringBuilder sb1 = sbFactory.get();
        StringBuilder sb2 = sbFactory.get();
        sb1.append("First");
        sb2.append("Second");
        System.out.println("\nFactory sb1: " + sb1);
        System.out.println("Factory sb2: " + sb2);
    }
}
