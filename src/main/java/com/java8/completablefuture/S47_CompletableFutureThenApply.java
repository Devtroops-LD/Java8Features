package com.java8.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * SNIPPET 47 - CompletableFuture thenApply, thenAccept, thenRun
 *
 * These methods chain operations on a CompletableFuture's result,
 * building asynchronous pipelines without blocking.
 *
 *  - thenApply(Function):  transform result (like Stream.map)  → CF<R>
 *  - thenAccept(Consumer): consume result, return void         → CF<Void>
 *  - thenRun(Runnable):    run after completion, no result     → CF<Void>
 *
 * Key interview points:
 *  - All three run in the same thread that completed the previous stage
 *  - thenApplyAsync/thenAcceptAsync/thenRunAsync run in a different thread
 *  - They are the async equivalent of Function.andThen()
 *  - Return a NEW CompletableFuture — original is unchanged
 */
public class S47_CompletableFutureThenApply {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ---- 1. thenApply(): transform the result ----
        CompletableFuture<String> upper = CompletableFuture
            .supplyAsync(() -> "hello java 8")
            .thenApply(String::toUpperCase)
            .thenApply(s -> "[" + s + "]");

        System.out.println("thenApply chain: " + upper.get()); // [HELLO JAVA 8]

        // ---- 2. Chaining multiple thenApply() transformations ----
        CompletableFuture<Integer> wordCount = CompletableFuture
            .supplyAsync(() -> "Streams are powerful in Java 8")
            .thenApply(sentence -> sentence.split(" "))
            .thenApply(words -> words.length);

        System.out.println("Word count: " + wordCount.get()); // 6

        // ---- 3. thenAccept(): consume without returning ----
        CompletableFuture<Void> logged = CompletableFuture
            .supplyAsync(() -> "Async result value")
            .thenAccept(value -> System.out.println("Received: " + value));
        logged.get(); // wait for the consumer to run

        // ---- 4. thenRun(): run after completion, no access to result ----
        CompletableFuture<Void> cleanup = CompletableFuture
            .supplyAsync(() -> performOperation())
            .thenRun(() -> System.out.println("Operation complete — cleanup started"));
        cleanup.get();

        // ---- 5. thenApplyAsync(): run transformation on a different thread ----
        CompletableFuture<String> async = CompletableFuture
            .supplyAsync(() -> {
                System.out.println("Supply on: " + Thread.currentThread().getName());
                return "data";
            })
            .thenApplyAsync(data -> {
                System.out.println("thenApplyAsync on: " + Thread.currentThread().getName());
                return data.toUpperCase();
            });
        System.out.println("Async result: " + async.get());

        // ---- 6. Practical pipeline: fetch -> parse -> save ----
        System.out.println("\n=== Real-World Pipeline ===");
        CompletableFuture<Void> pipeline = CompletableFuture
            .supplyAsync(() -> fetchRawData())           // step 1: fetch
            .thenApply(raw -> parseData(raw))            // step 2: parse
            .thenApply(parsed -> enrichData(parsed))     // step 3: enrich
            .thenAccept(final_ -> saveToDatabase(final_)); // step 4: save
        pipeline.get(); // wait for entire pipeline
    }

    static String performOperation() {
        try { Thread.sleep(50); } catch (InterruptedException e) { }
        return "done";
    }

    static String fetchRawData() {
        System.out.println("1. Fetching raw data...");
        return "{id:1, name:Alice, score:95}";
    }

    static String parseData(String raw) {
        System.out.println("2. Parsing: " + raw);
        return "ParsedData[Alice, 95]";
    }

    static String enrichData(String parsed) {
        System.out.println("3. Enriching: " + parsed);
        return parsed + " | grade=A";
    }

    static void saveToDatabase(String data) {
        System.out.println("4. Saved to DB: " + data);
    }
}
