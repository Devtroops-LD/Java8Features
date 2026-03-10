package com.java8.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * SNIPPET 48 - CompletableFuture thenCompose and thenCombine
 *
 *  - thenCompose(Function<T, CF<U>>): chain dependent async tasks (flatMap equivalent)
 *  - thenCombine(CF<U>, BiFunction): combine results of two INDEPENDENT async tasks
 *  - thenCombineAsync: same but runs combiner on a new thread
 *
 * Key interview points:
 *  - thenCompose avoids CF<CF<T>> — equivalent to flatMap in Streams
 *  - thenCombine runs two CFs in parallel and waits for BOTH to complete
 *  - Use thenCompose for sequential dependency: step 2 needs step 1's result
 *  - Use thenCombine for parallel independence: step 2 doesn't need step 1's result
 */
public class S48_CompletableFutureCombine {

    static String fetchUser(int userId) {
        sleep(100);
        System.out.println("  [fetched user " + userId + "]");
        return "User:" + userId;
    }

    static String fetchOrders(String userId) {
        sleep(150);
        System.out.println("  [fetched orders for " + userId + "]");
        return "Orders[" + userId + ": ord1, ord2, ord3]";
    }

    static Double fetchStockPrice(String symbol) {
        sleep(200);
        System.out.println("  [fetched price for " + symbol + "]");
        return symbol.equals("AAPL") ? 189.50 : 350.00;
    }

    static Double fetchExchangeRate(String currency) {
        sleep(180);
        System.out.println("  [fetched rate for " + currency + "]");
        return currency.equals("EUR") ? 1.08 : 0.79;
    }

    static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ---- 1. thenCompose(): sequential dependency (flatMap) ----
        // Step 2 (fetchOrders) depends on step 1's result (userId)
        System.out.println("=== thenCompose (sequential) ===");
        CompletableFuture<String> ordersForUser = CompletableFuture
            .supplyAsync(() -> fetchUser(42))
            .thenCompose(userId -> CompletableFuture.supplyAsync(() -> fetchOrders(userId)));

        System.out.println("Result: " + ordersForUser.get());

        // ---- 2. Without thenCompose (wrong - leads to CF<CF<String>>) ----
        // CompletableFuture<CompletableFuture<String>> WRONG = ... .thenApply(userId -> supplyAsync(...))
        // thenCompose flattens this correctly, just like Stream.flatMap()

        // ---- 3. thenCombine(): parallel independent tasks ----
        // Stock price and exchange rate are independent — run in parallel
        System.out.println("\n=== thenCombine (parallel) ===");
        long start = System.currentTimeMillis();

        CompletableFuture<Double> priceFuture = CompletableFuture.supplyAsync(() -> fetchStockPrice("AAPL"));
        CompletableFuture<Double> rateFuture  = CompletableFuture.supplyAsync(() -> fetchExchangeRate("EUR"));

        // Combine: multiply stock price by exchange rate when BOTH are ready
        CompletableFuture<String> combined = priceFuture.thenCombine(
            rateFuture,
            (price, rate) -> String.format("AAPL in EUR: %.2f", price * rate)
        );

        System.out.println(combined.get());
        System.out.println("Time: " + (System.currentTimeMillis() - start) + "ms (parallel, ~200ms)");

        // ---- 4. thenCombine for aggregating two services ----
        System.out.println("\n=== Aggregating two services ===");
        CompletableFuture<String> firstName = CompletableFuture.supplyAsync(() -> { sleep(80); return "John"; });
        CompletableFuture<String> lastName  = CompletableFuture.supplyAsync(() -> { sleep(100); return "Doe"; });

        String fullName = firstName.thenCombine(lastName, (f, l) -> f + " " + l).get();
        System.out.println("Full name: " + fullName);

        // ---- 5. acceptEither(): first one wins ----
        System.out.println("\n=== acceptEither (first wins) ===");
        CompletableFuture<String> fast = CompletableFuture.supplyAsync(() -> { sleep(50);  return "Fast result"; });
        CompletableFuture<String> slow = CompletableFuture.supplyAsync(() -> { sleep(200); return "Slow result"; });

        fast.acceptEither(slow, result -> System.out.println("First to finish: " + result)).get();
    }
}
