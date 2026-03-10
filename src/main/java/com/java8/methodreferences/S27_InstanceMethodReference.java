package com.java8.methodreferences;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * SNIPPET 27 - Instance Method Reference on a Specific Object (instance::method)
 *
 * This type of method reference refers to a method on a PARTICULAR (bound) instance.
 * The instance is captured at the time the reference is created.
 *
 * Syntax: objectInstance::instanceMethod
 * Equivalent lambda: (args) -> objectInstance.instanceMethod(args)
 *
 * Key interview points:
 *  - "Bound" method reference — the receiver object is already specified
 *  - The captured instance is effectively final (similar to variable capture in lambdas)
 *  - Common usage: System.out::println (System.out is the specific PrintStream instance)
 */
public class S27_InstanceMethodReference {

    static class Printer {
        String prefix;
        Printer(String prefix) { this.prefix = prefix; }

        void print(String message) {
            System.out.println(prefix + ": " + message);
        }

        String format(String s) {
            return "[" + prefix + "] " + s;
        }
    }

    public static void main(String[] args) {

        // ---- 1. System.out::println — most common instance method reference ----
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");
        fruits.forEach(System.out::println); // System.out is the bound instance

        // ---- 2. Bound instance method reference on a custom object ----
        Printer errorPrinter = new Printer("ERROR");
        Printer infoPrinter  = new Printer("INFO");

        Consumer<String> logError = errorPrinter::print; // bound to errorPrinter
        Consumer<String> logInfo  = infoPrinter::print;  // bound to infoPrinter

        logError.accept("File not found");
        logInfo.accept("Application started");

        // ---- 3. Using bound instance method in Stream ----
        System.out.println("\n=== Stream with bound method ref ===");
        Printer formatPrinter = new Printer("LOG");
        fruits.stream()
              .map(formatPrinter::format)  // calls formatPrinter.format() on each fruit
              .forEach(System.out::println);

        // ---- 4. StringBuilder::append — bound to a specific StringBuilder ----
        StringBuilder sb = new StringBuilder();
        Consumer<String> appender = sb::append; // bound to this specific sb

        fruits.forEach(appender);
        System.out.println("\nBuilt string: " + sb.toString());

        // ---- 5. Supplier bound to a specific instance ----
        // Returns the result of a no-arg method on a specific object
        String text = "  Hello World  ";
        Supplier<String> trimmer = text::trim;  // text is the bound instance
        System.out.println("\nTrimmed: '" + trimmer.get() + "'");

        // ---- 6. Bound method with streams — case-insensitive sort using a collator ----
        java.text.Collator collator = java.text.Collator.getInstance();
        List<String> names = Arrays.asList("charlie", "Alice", "bob", "Diana");
        names.sort(collator::compare); // collator is the bound instance
        System.out.println("\nCase-insensitive sorted: " + names);
    }
}
