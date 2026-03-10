package com.java8.lambdas;

/**
 * SNIPPET 01 - Basic Lambda Expressions
 *
 * A lambda expression is a concise way to represent an anonymous function.
 * Syntax: (parameters) -> expression  OR  (parameters) -> { statements; }
 *
 * Key interview points:
 *  - Lambdas implement functional interfaces (interfaces with exactly one abstract method)
 *  - They enable functional-style programming in Java
 *  - No need to write boilerplate anonymous class code
 */
public class S01_BasicLambda {

    // A functional interface with one abstract method
    @FunctionalInterface
    interface Greeting {
        void sayHello(String name);
    }

    // A functional interface that returns a value
    @FunctionalInterface
    interface MathOperation {
        int operate(int a, int b);
    }

    public static void main(String[] args) {

        // ---- 1. Lambda with no parameters ----
        Runnable noParam = () -> System.out.println("Lambda with no parameters");
        noParam.run();

        // ---- 2. Lambda with one parameter (parentheses optional for single param) ----
        Greeting greet = name -> System.out.println("Hello, " + name + "!");
        greet.sayHello("Java 8");

        // ---- 3. Lambda with multiple parameters ----
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;
        System.out.println("Add: " + add.operate(5, 3));
        System.out.println("Multiply: " + multiply.operate(5, 3));

        // ---- 4. Lambda with a block body (multiple statements) ----
        MathOperation divide = (a, b) -> {
            if (b == 0) throw new ArithmeticException("Cannot divide by zero");
            return a / b;
        };
        System.out.println("Divide: " + divide.operate(10, 2));

        // ---- 5. Lambda assigned to java.util.function.Runnable ----
        // Before Java 8 (anonymous class)
        Runnable oldStyle = new Runnable() {
            @Override
            public void run() {
                System.out.println("Old style anonymous class");
            }
        };

        // After Java 8 (lambda)
        Runnable newStyle = () -> System.out.println("New style lambda");

        oldStyle.run();
        newStyle.run();
    }
}
