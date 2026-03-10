package com.java8.methodreferences;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * SNIPPET 26 - Static Method References (ClassName::staticMethod)
 *
 * A method reference is a compact, readable lambda that calls an existing method.
 * Static method references refer to static methods of a class.
 *
 * Syntax: ClassName::staticMethodName
 * Equivalent lambda: (args) -> ClassName.staticMethodName(args)
 *
 * Key interview points:
 *  - Method references are just shorthand for certain lambdas (same bytecode)
 *  - Four types: static, instance (specific object), instance (arbitrary object), constructor
 *  - Used anywhere a functional interface is expected
 *  - Improves readability when the lambda just delegates to an existing method
 */
public class S26_StaticMethodReference {

    static int doubleIt(int n) { return n * 2; }
    static boolean isPositive(int n) { return n > 0; }
    static String formatNumber(int n) { return "Number: " + n; }

    public static void main(String[] args) {

        // ---- 1. Math::abs — static method reference ----
        List<Integer> numbers = Arrays.asList(-3, 5, -1, 8, -7, 2);

        // Lambda version:
        List<Integer> absLambda = numbers.stream()
                                         .map(n -> Math.abs(n))
                                         .collect(Collectors.toList());
        // Method reference (shorter, same effect):
        List<Integer> absRef = numbers.stream()
                                      .map(Math::abs)
                                      .collect(Collectors.toList());
        System.out.println("Absolute values: " + absRef);

        // ---- 2. Custom static method reference ----
        List<Integer> doubled = numbers.stream()
                                       .map(S26_StaticMethodReference::doubleIt)
                                       .collect(Collectors.toList());
        System.out.println("Doubled: " + doubled);

        List<Integer> positives = numbers.stream()
                                         .filter(S26_StaticMethodReference::isPositive)
                                         .collect(Collectors.toList());
        System.out.println("Positives: " + positives);

        // ---- 3. Integer::parseInt — String to int ----
        List<String> strNums = Arrays.asList("10", "20", "30", "40");
        List<Integer> parsed = strNums.stream()
                                      .map(Integer::parseInt) // static method ref
                                      .collect(Collectors.toList());
        System.out.println("Parsed ints: " + parsed);

        // ---- 4. Integer::sum — used in reduce ----
        int total = parsed.stream()
                          .reduce(0, Integer::sum); // Integer.sum(a,b) is static
        System.out.println("Total: " + total); // 100

        // ---- 5. Static method reference with BiFunction ----
        BiFunction<String, String, String> concat = String::join;
        // String.join(delimiter, str1, str2) — but here we use the 2-arg variant
        BiFunction<Integer, Integer, Integer> maxOf = Math::max;
        System.out.println("Max(7, 13): " + maxOf.apply(7, 13)); // 13

        // ---- 6. Function using static formatting method ----
        Function<Integer, String> format = S26_StaticMethodReference::formatNumber;
        numbers.stream()
               .filter(S26_StaticMethodReference::isPositive)
               .map(format)
               .forEach(System.out::println);
    }
}
