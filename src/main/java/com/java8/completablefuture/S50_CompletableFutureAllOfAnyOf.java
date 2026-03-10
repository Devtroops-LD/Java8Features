package com.java8.completablefuture;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

/**
 * SNIPPET 50 - CompletableFuture allOf(), anyOf() and Fan-Out/Fan-In Patterns
 *
 * When you need to coordinate multiple async tasks:
 *  - allOf(CF...):  waits for ALL tasks to complete (fan-in)
 *  - anyOf(CF...):  returns when the FIRST task completes
 *
 * Key interview points:
 *  - allOf() returns CF<Void> — you must manually collect individual results
 *  - anyOf() returns CF<Object> — need to cast the result
 *  - Fan-out: start N tasks in parallel
 *  - Fan-in: aggregate all N results after they complete
 *  - This pattern dramatically reduces total latency vs sequential execution
 */
public class S50_CompletableFutureAllOfAnyOf {

    // Simulate a service call with a delay
    static String callService(String serviceName, int delayMs) {
        try { Thread.sleep(delayMs); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.println("  [" + serviceName + " completed in " + delayMs + "ms]");
        return serviceName + "_result";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ---- 1. allOf(): wait for ALL to finish ----
        System.out.println("=== allOf(): Parallel service calls ===");
        long start = System.currentTimeMillis();

        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() -> callService("UserService",   300));
        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> callService("OrderService",  200));
        CompletableFuture<String> cf3 = CompletableFuture.supplyAsync(() -> callService("PaymentService",250));

        // allOf waits for all — but returns CF<Void>
        CompletableFuture<Void> all = CompletableFuture.allOf(cf1, cf2, cf3);
        all.get(); // blocks until all three are done

        // Collect results manually after all are done
        System.out.println("User:    " + cf1.get());
        System.out.println("Orders:  " + cf2.get());
        System.out.println("Payment: " + cf3.get());
        System.out.println("Total time: " + (System.currentTimeMillis() - start) + "ms (~300ms, not 750ms)");

        // ---- 2. allOf + Stream: Fan-Out/Fan-In pattern ----
        System.out.println("\n=== Fan-Out/Fan-In with Stream ===");
        List<String> endpoints = Arrays.asList("api/users", "api/products", "api/orders", "api/reviews");

        // Fan-out: start all requests in parallel
        List<CompletableFuture<String>> futures = endpoints.stream()
            .map(ep -> CompletableFuture.supplyAsync(() -> callService(ep, 100 + ep.length() * 10)))
            .collect(Collectors.toList());

        // Fan-in: wait for all and collect results
        CompletableFuture<Void> allDone = CompletableFuture.allOf(
            futures.toArray(new CompletableFuture[0])
        );

        // After all complete, join all results into a list
        CompletableFuture<List<String>> allResults = allDone.thenApply(v ->
            futures.stream().map(CompletableFuture::join).collect(Collectors.toList())
        );

        System.out.println("All results: " + allResults.get());

        // ---- 3. anyOf(): return the FIRST completed result ----
        System.out.println("\n=== anyOf(): First wins ===");
        CompletableFuture<String> fast   = CompletableFuture.supplyAsync(() -> callService("FastCache",  50));
        CompletableFuture<String> medium = CompletableFuture.supplyAsync(() -> callService("ReadReplica",150));
        CompletableFuture<String> slow   = CompletableFuture.supplyAsync(() -> callService("PrimaryDB",  300));

        // anyOf returns the first to complete
        Object firstResult = CompletableFuture.anyOf(fast, medium, slow).get();
        System.out.println("First to finish: " + firstResult);
        Thread.sleep(400); // wait for others to finish their logs

        // ---- 4. Practical: dashboard aggregator ----
        System.out.println("\n=== Dashboard Data Aggregator ===");
        long dashStart = System.currentTimeMillis();

        CompletableFuture<String> userCF    = CompletableFuture.supplyAsync(() -> callService("UserProfile",   120));
        CompletableFuture<String> ordersCF  = CompletableFuture.supplyAsync(() -> callService("RecentOrders",   90));
        CompletableFuture<String> notifCF   = CompletableFuture.supplyAsync(() -> callService("Notifications",  80));
        CompletableFuture<String> recCF     = CompletableFuture.supplyAsync(() -> callService("Recommendations",150));

        // Combine all four into a dashboard string
        CompletableFuture<String> dashboard = CompletableFuture
            .allOf(userCF, ordersCF, notifCF, recCF)
            .thenApply(v -> String.join(" | ",
                userCF.join(), ordersCF.join(), notifCF.join(), recCF.join()
            ));

        System.out.println("Dashboard: " + dashboard.get());
        System.out.println("Load time: " + (System.currentTimeMillis() - dashStart) + "ms (~150ms, not 440ms)");
    }
}
