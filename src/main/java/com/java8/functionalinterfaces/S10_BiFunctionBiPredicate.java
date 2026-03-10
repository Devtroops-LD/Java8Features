package com.java8.functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;

/**
 * SNIPPET 10 - BiFunction, BiPredicate, BinaryOperator
 *
 * Java 8 provides "Bi" variants of the core functional interfaces
 * for cases where you need to operate on two arguments.
 *
 * Key interview points:
 *  - BiFunction<T,U,R>: takes T and U, returns R
 *  - BiPredicate<T,U>:  takes T and U, returns boolean (and/or/negate)
 *  - BinaryOperator<T>: special BiFunction where T == U == R (e.g., reduce)
 *  - Common use case: combining two values, comparison logic, fold operations
 */
public class S10_BiFunctionBiPredicate {

    public static void main(String[] args) {

        // ---- 1. BiFunction: combine two inputs into one output ----
        BiFunction<String, Integer, String> repeatStr = (s, n) -> s.repeat(n);
        System.out.println(repeatStr.apply("Ha", 3)); // HaHaHa

        // ---- 2. BiFunction: build a formatted message ----
        BiFunction<String, Integer, String> formatScore =
            (name, score) -> name + " scored " + score + " points";
        System.out.println(formatScore.apply("Alice", 95));

        // ---- 3. BiFunction.andThen() — transform the result ----
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        // After multiplying, convert result to a formatted string
        BiFunction<Integer, Integer, String> multiplyAndFormat =
            multiply.andThen(result -> "Result = " + result);
        System.out.println(multiplyAndFormat.apply(6, 7)); // Result = 42

        // ---- 4. BiPredicate: test a condition on two arguments ----
        BiPredicate<String, String> startsWith = (str, prefix) -> str.startsWith(prefix);
        System.out.println("\n'Java8' starts with 'Java': " + startsWith.test("Java8", "Java"));
        System.out.println("'Python' starts with 'Java': " + startsWith.test("Python", "Java"));

        // ---- 5. BiPredicate chaining with and() / or() / negate() ----
        BiPredicate<Integer, Integer> sumIsEven   = (a, b) -> (a + b) % 2 == 0;
        BiPredicate<Integer, Integer> bothPositive = (a, b) -> a > 0 && b > 0;
        BiPredicate<Integer, Integer> combined     = sumIsEven.and(bothPositive);

        System.out.println("\n3+5=8 even AND both positive: " + combined.test(3, 5)); // true
        System.out.println("-3+5=2 even AND both positive: "+ combined.test(-3, 5)); // false

        // ---- 6. BinaryOperator — reduce two same-typed values to one ----
        BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
        BinaryOperator<Integer> sum = Integer::sum;

        List<Integer> numbers = Arrays.asList(3, 7, 1, 9, 4);
        // Use BinaryOperator with reduce
        int maxVal = numbers.stream().reduce(Integer.MIN_VALUE, max);
        int total  = numbers.stream().reduce(0, sum);
        System.out.println("\nMax value: " + maxVal); // 9
        System.out.println("Sum:       " + total);    // 24

        // ---- 7. BinaryOperator for String concatenation ----
        BinaryOperator<String> concat = (a, b) -> a + " " + b;
        String sentence = Arrays.asList("Java", "8", "is", "powerful")
                                .stream()
                                .reduce("", concat)
                                .trim();
        System.out.println("Sentence: " + sentence);
    }
}
