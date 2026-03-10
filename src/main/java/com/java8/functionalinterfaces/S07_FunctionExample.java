package com.java8.functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

/**
 * SNIPPET 07 - Function<T,R> Functional Interface
 *
 * Function<T,R> represents a function that accepts one argument of type T
 * and produces a result of type R.
 * Abstract method: R apply(T t)
 *
 * Key interview points:
 *  - Used for transforming/mapping data (common in Stream.map())
 *  - andThen() chains f first, then g
 *  - compose() chains g first, then f
 *  - UnaryOperator<T> extends Function<T,T> — input and output same type
 *  - BiFunction<T,U,R> takes two arguments
 */
public class S07_FunctionExample {

    public static void main(String[] args) {

        // ---- 1. Basic Function: convert String to its length ----
        Function<String, Integer> lengthOf = String::length;
        System.out.println("Length of 'Java8': " + lengthOf.apply("Java8")); // 5

        // ---- 2. Function with Stream.map() ----
        List<String> words = Arrays.asList("lambda", "stream", "optional", "default");
        List<Integer> lengths = words.stream()
                                     .map(lengthOf)
                                     .collect(Collectors.toList());
        System.out.println("Lengths: " + lengths);

        // ---- 3. Chaining with andThen() ----
        Function<String, String> toUpper = String::toUpperCase;
        Function<String, String> addExclaim = s -> s + "!";
        Function<String, String> shout = toUpper.andThen(addExclaim);
        System.out.println("\nShout 'java': " + shout.apply("java")); // JAVA!

        // ---- 4. Chaining with compose() (reverse order) ----
        Function<Integer, Integer> doubleIt   = x -> x * 2;
        Function<Integer, Integer> addFive    = x -> x + 5;
        // compose: addFive runs first, then doubleIt
        Function<Integer, Integer> addThenDouble = doubleIt.compose(addFive);
        System.out.println("(3 + 5) * 2 = " + addThenDouble.apply(3)); // 16

        // ---- 5. UnaryOperator — special Function where T == R ----
        UnaryOperator<String> trim = String::trim;
        UnaryOperator<String> toLowerCase = String::toLowerCase;
        // Chain two UnaryOperators
        UnaryOperator<String> normalize = s -> trim.andThen(toLowerCase).apply(s);
        System.out.println("\nNormalized: '" + normalize.apply("  HELLO  ") + "'"); // hello

        // ---- 6. BiFunction — accepts two arguments ----
        BiFunction<String, Integer, String> repeat = (str, times) -> str.repeat(times);
        System.out.println("\nRepeat 'AB' 3 times: " + repeat.apply("AB", 3)); // ABABAB

        // ---- 7. Function as a transformation table (map of converters) ----
        Function<Double, Double> celsiusToFahrenheit = c -> c * 9 / 5 + 32;
        Function<Double, Double> fahrenheitToCelsius = f -> (f - 32) * 5 / 9;
        System.out.println("\n100°C = " + celsiusToFahrenheit.apply(100.0) + "°F");
        System.out.println("212°F = " + fahrenheitToCelsius.apply(212.0) + "°C");
    }
}
