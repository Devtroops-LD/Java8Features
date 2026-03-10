package com.java8.lambdas;

import java.util.function.Supplier;

/**
 * SNIPPET 04 - Variable Capture in Lambda Expressions
 *
 * Lambdas can capture (use) variables from their enclosing scope.
 * However, captured local variables must be effectively final —
 * meaning their value is never changed after assignment.
 *
 * Key interview points:
 *  - Instance variables and static variables can be freely read/modified
 *  - Local variables captured by a lambda must be effectively final
 *  - "Effectively final" means the variable is never reassigned, even if
 *    not explicitly declared with the 'final' keyword
 *  - This restriction exists because lambdas may run in a different thread
 */
public class S04_LambdaVariableCapture {

    static int staticCounter = 0;   // static field — mutable in lambda
    int instanceCounter = 0;        // instance field — mutable in lambda

    public void demonstrateCapture() {

        // ---- 1. Capturing an effectively final local variable ----
        String prefix = "Hello";  // effectively final (never reassigned)
        Supplier<String> greeter = () -> prefix + ", Java 8!";
        System.out.println(greeter.get());

        // ---- COMPILE ERROR if you try this: ----
        // prefix = "Hi";  // would make 'prefix' NOT effectively final
        // Supplier<String> broken = () -> prefix + " World";

        // ---- 2. Lambdas CAN modify static fields ----
        Runnable incrementStatic = () -> staticCounter++;
        incrementStatic.run();
        incrementStatic.run();
        System.out.println("Static counter: " + staticCounter); // 2

        // ---- 3. Lambdas CAN modify instance fields ----
        Runnable incrementInstance = () -> instanceCounter++;
        incrementInstance.run();
        incrementInstance.run();
        System.out.println("Instance counter: " + instanceCounter); // 2

        // ---- 4. Using effectively final inside a loop ----
        // Must copy the loop variable to an effectively final local
        int[] values = {1, 2, 3, 4, 5};
        for (int val : values) {
            // 'val' is effectively final in each iteration of enhanced for-loop
            Supplier<Integer> squared = () -> val * val;
            System.out.println(val + " squared = " + squared.get());
        }
    }

    public static void main(String[] args) {
        new S04_LambdaVariableCapture().demonstrateCapture();
    }
}
