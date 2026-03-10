package com.java8.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

/**
 * SNIPPET 49 - CompletableFuture Exception Handling
 *
 * Async exceptions must be explicitly handled in CompletableFuture pipelines.
 * Three main approaches:
 *  - exceptionally(Function<Throwable, T>): like a catch block — returns fallback
 *  - handle(BiFunction<T, Throwable, R>): always runs (like finally) — handles both success and failure
 *  - whenComplete(BiConsumer<T, Throwable>): observe result or error, doesn't change the value
 *
 * Key interview points:
 *  - Exceptions in async tasks are wrapped in CompletionException
 *  - exceptionally() only runs on failure (like catch)
 *  - handle() runs on BOTH success and failure (like try-catch-return)
 *  - whenComplete() is for side effects — it doesn't change the value/exception
 *  - get() unwraps CompletionException to the original ExecutionException
 */
public class S49_CompletableFutureException {

    static String riskyOperation(boolean shouldFail) {
        if (shouldFail) throw new RuntimeException("Service unavailable!");
        return "Success data";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ---- 1. exceptionally(): provide a fallback value on failure ----
        System.out.println("=== exceptionally() ===");
        CompletableFuture<String> withFallback = CompletableFuture
            .supplyAsync(() -> riskyOperation(true))   // throws
            .exceptionally(ex -> {
                System.out.println("  Caught: " + ex.getMessage());
                return "Fallback value";               // returned instead of exception
            });
        System.out.println("Result: " + withFallback.get()); // Fallback value

        // No exception — exceptionally() is skipped
        CompletableFuture<String> noException = CompletableFuture
            .supplyAsync(() -> riskyOperation(false))
            .exceptionally(ex -> "Fallback (should not appear)");
        System.out.println("No-error result: " + noException.get()); // Success data

        // ---- 2. handle(): runs on both success AND failure ----
        System.out.println("\n=== handle() ===");
        CompletableFuture<String> handled = CompletableFuture
            .supplyAsync(() -> riskyOperation(true))
            .handle((result, ex) -> {
                if (ex != null) {
                    System.out.println("  Handling error: " + ex.getMessage());
                    return "Handled fallback";
                }
                return result.toUpperCase(); // success path
            });
        System.out.println("Handled (fail): " + handled.get());

        CompletableFuture<String> handledSuccess = CompletableFuture
            .supplyAsync(() -> riskyOperation(false))
            .handle((result, ex) -> {
                if (ex != null) return "Error: " + ex.getMessage();
                return "OK: " + result.toUpperCase(); // success path executes
            });
        System.out.println("Handled (ok):   " + handledSuccess.get());

        // ---- 3. whenComplete(): observe without changing result ----
        System.out.println("\n=== whenComplete() ===");
        CompletableFuture<String> observed = CompletableFuture
            .supplyAsync(() -> riskyOperation(false))
            .whenComplete((result, ex) -> {
                if (ex != null) System.out.println("  ERROR: " + ex.getMessage());
                else            System.out.println("  SUCCESS: " + result);
                // Doesn't change result — just observes
            });
        System.out.println("whenComplete result: " + observed.get()); // original value preserved

        // ---- 4. Chaining after exceptionally() ----
        System.out.println("\n=== Chain after exceptionally() ===");
        String result = CompletableFuture
            .supplyAsync(() -> riskyOperation(true))
            .exceptionally(ex -> "fallback")
            .thenApply(String::toUpperCase)    // continues with fallback value
            .get();
        System.out.println("Chained: " + result); // FALLBACK

        // ---- 5. Exception propagation through pipeline ----
        System.out.println("\n=== Exception propagation ===");
        CompletableFuture<String> pipeline = CompletableFuture
            .supplyAsync(() -> riskyOperation(true)) // throws
            .thenApply(s -> s + " transformed")      // SKIPPED due to exception
            .thenApply(s -> s + " enriched")         // SKIPPED
            .exceptionally(ex -> "Caught at end: " + ex.getCause().getMessage());
        System.out.println(pipeline.get());

        // ---- 6. completeExceptionally(): manually fail a CompletableFuture ----
        System.out.println("\n=== completeExceptionally() ===");
        CompletableFuture<String> manual = new CompletableFuture<>();
        manual.completeExceptionally(new IllegalStateException("Manual failure"));
        String manualResult = manual.exceptionally(ex -> "Caught manual: " + ex.getMessage()).get();
        System.out.println(manualResult);
    }
}
