package com.java8.functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * SNIPPET 08 - Consumer<T> Functional Interface
 *
 * Consumer<T> represents an operation that accepts a single argument
 * and returns no result (void). It is used for side-effect operations.
 * Abstract method: void accept(T t)
 *
 * Key interview points:
 *  - Used for printing, logging, saving, or any side-effect action
 *  - andThen() chains two consumers — both execute in sequence
 *  - BiConsumer<T,U> consumes two arguments
 *  - forEach() on collections accepts a Consumer
 */
public class S08_ConsumerExample {

    static class Order {
        String id;
        double amount;
        Order(String id, double amount) { this.id = id; this.amount = amount; }
        @Override public String toString() { return "Order[" + id + ", $" + amount + "]"; }
    }

    public static void main(String[] args) {

        // ---- 1. Basic Consumer: print an item ----
        Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());
        printUpperCase.accept("hello world"); // HELLO WORLD

        // ---- 2. Consumer with forEach ----
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("\n=== forEach with Consumer ===");
        Consumer<String> greet = name -> System.out.println("Hello, " + name + "!");
        names.forEach(greet);

        // ---- 3. andThen() — chain two consumers (both run on the same input) ----
        Consumer<String> printOriginal = s -> System.out.print("Original: " + s);
        Consumer<String> printLength   = s -> System.out.println(" | Length: " + s.length());
        Consumer<String> printBoth     = printOriginal.andThen(printLength);

        System.out.println("\n=== andThen() chaining ===");
        names.forEach(printBoth);

        // ---- 4. Consumer for business logic (e.g., processing orders) ----
        List<Order> orders = Arrays.asList(
            new Order("ORD-001", 250.00),
            new Order("ORD-002", 1500.00),
            new Order("ORD-003", 89.99)
        );

        Consumer<Order> logOrder     = o -> System.out.println("Processing: " + o);
        Consumer<Order> applyDiscount = o -> {
            // Apply 10% discount for orders over $1000
            if (o.amount > 1000) {
                System.out.println("  => Discount applied! New amount: $" + (o.amount * 0.9));
            }
        };

        // Chain: first log, then check discount
        Consumer<Order> processOrder = logOrder.andThen(applyDiscount);
        System.out.println("\n=== Order Processing Pipeline ===");
        orders.forEach(processOrder);

        // ---- 5. BiConsumer — consumes two arguments ----
        BiConsumer<String, Integer> printRepeat = (str, times) -> {
            for (int i = 0; i < times; i++) System.out.print(str + " ");
            System.out.println();
        };
        System.out.println("\n=== BiConsumer ===");
        printRepeat.accept("Java8", 3); // Java8 Java8 Java8
    }
}
