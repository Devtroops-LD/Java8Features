package com.java8.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * SNIPPET 46 - CompletableFuture Basics
 *
 * CompletableFuture is Java 8's framework for async, non-blocking computation.
 * It extends Future with a rich composition API.
 *
 * Key interview points:
 *  - runAsync(Runnable): async void task (fire and forget)
 *  - supplyAsync(Supplier): async task that returns a value
 *  - get() blocks until done (can throw checked exceptions)
 *  - join() also blocks but throws unchecked CompletionException
 *  - By default uses ForkJoinPool.commonPool(); pass custom Executor for control
 *  - CompletableFuture vs Future: CF is composable, completable manually, non-blocking
 */
public class S46_CompletableFutureBasics {

    // Simulates a slow I/O or computation
    static String fetchUserData(int userId) {
        try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return "UserData{id=" + userId + ", name=User" + userId + "}";
    }

    static int computeScore(String userData) {
        try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return userData.hashCode() % 100; // fake score
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ---- 1. runAsync(): fire-and-forget async task ----
        CompletableFuture<Void> fireAndForget = CompletableFuture.runAsync(() -> {
            System.out.println("[async] Running background task on: " + Thread.currentThread().getName());
        });
        fireAndForget.get(); // wait for it to finish

        // ---- 2. supplyAsync(): async task returning a value ----
        CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> fetchUserData(42));
        System.out.println("While fetching user, doing other work...");
        String userData = userFuture.get(); // blocks here
        System.out.println("Got: " + userData);

        // ---- 3. Complete a CompletableFuture manually ----
        CompletableFuture<String> manual = new CompletableFuture<>();
        // In real code, another thread would call complete()
        manual.complete("Manually completed value");
        System.out.println("\nManual: " + manual.get());

        // ---- 4. isDone() and isCancelled() ----
        CompletableFuture<Integer> cf = CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(500); } catch (InterruptedException e) { }
            return 42;
        });
        System.out.println("\nBefore done: isDone=" + cf.isDone());
        cf.get(); // wait
        System.out.println("After done:  isDone=" + cf.isDone());

        // ---- 5. join() vs get() ----
        // get()  throws checked ExecutionException + InterruptedException
        // join() throws unchecked CompletionException — cleaner for stream/lambda use
        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> "join result");
        String joinResult = cf2.join(); // no checked exception
        System.out.println("\njoin(): " + joinResult);

        // ---- 6. completedFuture(): already-done future (useful for testing/mocking) ----
        CompletableFuture<String> done = CompletableFuture.completedFuture("already done");
        System.out.println("completedFuture: " + done.get());
        System.out.println("isDone: " + done.isDone()); // true immediately

        // ---- 7. Measuring async execution time ----
        long start = System.currentTimeMillis();
        CompletableFuture<String> timed = CompletableFuture.supplyAsync(() -> fetchUserData(1));
        System.out.println("\nFetching asynchronously...");
        String result = timed.get();
        System.out.println("Result: " + result);
        System.out.println("Time: " + (System.currentTimeMillis() - start) + "ms");
    }
}
