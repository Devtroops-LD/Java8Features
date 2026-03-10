package com.java8.lambdas;

import java.util.function.Function;
import java.util.function.Predicate;

/**
 * SNIPPET 05 - Lambda Chaining (Composing Functions and Predicates)
 *
 * Java 8 functional interfaces provide default methods to compose
 * multiple lambdas into a single pipeline — a core functional programming concept.
 *
 * Key interview points:
 *  - Predicate.and(), or(), negate() compose boolean conditions
 *  - Function.andThen() chains functions left to right: f then g
 *  - Function.compose() chains right to left: g then f
 *  - Chaining avoids intermediate variables and reads like a pipeline
 */
public class S05_LambdaChaining {

    public static void main(String[] args) {

        // ---- 1. Predicate chaining with and() ----
        Predicate<Integer> isPositive  = n -> n > 0;
        Predicate<Integer> isEven      = n -> n % 2 == 0;
        Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);

        System.out.println("4 is positive AND even: "  + isPositiveAndEven.test(4));   // true
        System.out.println("-4 is positive AND even: " + isPositiveAndEven.test(-4));  // false

        // ---- 2. Predicate chaining with or() ----
        Predicate<String> isEmpty   = String::isEmpty;
        Predicate<String> isNull    = s -> s == null;
        Predicate<String> isNullOrEmpty = isNull.or(isEmpty);

        System.out.println("\n\"\" is null or empty: " + isNullOrEmpty.test(""));       // true
        System.out.println("\"hi\" is null or empty: " + isNullOrEmpty.test("hi"));    // false

        // ---- 3. Predicate negate() ----
        Predicate<Integer> isOdd = isEven.negate();
        System.out.println("\n3 is odd: " + isOdd.test(3)); // true
        System.out.println("4 is odd: " + isOdd.test(4)); // false

        // ---- 4. Function.andThen() — compose left to right ----
        // Pipeline: multiply by 2, then add 10
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
        Function<Integer, Integer> addTen      = x -> x + 10;
        Function<Integer, Integer> multiplyThenAdd = multiplyBy2.andThen(addTen);

        System.out.println("\n5 * 2 + 10 = " + multiplyThenAdd.apply(5)); // 20

        // ---- 5. Function.compose() — compose right to left ----
        // Pipeline: add 10 first, then multiply by 2
        Function<Integer, Integer> addThenMultiply = multiplyBy2.compose(addTen);
        System.out.println("(5 + 10) * 2 = " + addThenMultiply.apply(5)); // 30

        // ---- 6. Chaining String transformations ----
        Function<String, String> trim       = String::trim;
        Function<String, String> toUpper    = String::toUpperCase;
        Function<String, String> addBracket = s -> "[" + s + "]";

        Function<String, String> pipeline = trim.andThen(toUpper).andThen(addBracket);
        System.out.println("\nPipeline result: " + pipeline.apply("  java8  ")); // [JAVA8]
    }
}
