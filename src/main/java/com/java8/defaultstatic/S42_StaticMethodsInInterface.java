package com.java8.defaultstatic;

import java.util.Objects;

/**
 * SNIPPET 42 - Static Methods in Interfaces
 *
 * Java 8 allows interfaces to declare static methods with implementations.
 * Static interface methods belong to the interface, not the implementing class.
 *
 * Key interview points:
 *  - Static interface methods are NOT inherited by implementing classes
 *  - Called via InterfaceName.staticMethod() — cannot be called on instance
 *  - Used as factory/utility methods closely related to the interface contract
 *  - Cannot be overridden — they are resolved at compile time
 *  - Example: Comparator.comparing(), List.of() (Java 9), Map.of() (Java 9)
 */
public class S42_StaticMethodsInInterface {

    interface Validator<T> {

        // Abstract method — must be implemented
        boolean isValid(T value);

        // Default method — composable validators
        default Validator<T> and(Validator<T> other) {
            return value -> this.isValid(value) && other.isValid(value);
        }

        default Validator<T> or(Validator<T> other) {
            return value -> this.isValid(value) || other.isValid(value);
        }

        default Validator<T> negate() {
            return value -> !this.isValid(value);
        }

        // Static factory methods — utility, not inherited
        static Validator<String> notNull() {
            return value -> value != null;
        }

        static Validator<String> notEmpty() {
            return value -> value != null && !value.isEmpty();
        }

        static Validator<String> minLength(int min) {
            return value -> value != null && value.length() >= min;
        }

        static Validator<String> maxLength(int max) {
            return value -> value != null && value.length() <= max;
        }

        static Validator<Integer> inRange(int min, int max) {
            return value -> value != null && value >= min && value <= max;
        }
    }

    // Implementing class — static methods are NOT inherited
    static class StringValidator implements Validator<String> {
        private final int minLen;
        StringValidator(int minLen) { this.minLen = minLen; }

        @Override
        public boolean isValid(String value) {
            return value != null && value.length() >= minLen;
        }
        // NOTE: Validator.notNull() is NOT accessible as this.notNull()
    }

    public static void main(String[] args) {

        // ---- 1. Using static interface methods as factories ----
        Validator<String> notEmpty   = Validator.notEmpty();
        Validator<String> minLen5    = Validator.minLength(5);
        Validator<String> maxLen20   = Validator.maxLength(20);

        System.out.println("'' is not empty:       " + notEmpty.isValid(""));     // false
        System.out.println("'hello' is not empty:  " + notEmpty.isValid("hello")); // true
        System.out.println("'hi' min length 5:     " + minLen5.isValid("hi"));    // false
        System.out.println("'hello' min length 5:  " + minLen5.isValid("hello")); // true

        // ---- 2. Compose validators using default methods ----
        Validator<String> passwordValidator = Validator.minLength(8)
                                                       .and(Validator.maxLength(20))
                                                       .and(value -> value.matches(".*[A-Z].*"))
                                                       .and(value -> value.matches(".*[0-9].*"));

        String[] passwords = {"pass", "Password1", "toolongpasswordthatexceedslimit1A", "Secure@123"};
        System.out.println("\n=== Password Validation ===");
        for (String pw : passwords) {
            System.out.println("'" + pw + "': " + (passwordValidator.isValid(pw) ? "VALID" : "INVALID"));
        }

        // ---- 3. Numeric range validator ----
        Validator<Integer> ageValidator = Validator.inRange(18, 65);
        System.out.println("\n=== Age Validation ===");
        for (int age : new int[]{15, 18, 35, 65, 70}) {
            System.out.println("Age " + age + ": " + (ageValidator.isValid(age) ? "OK" : "INVALID"));
        }

        // ---- 4. Demonstrating static methods are NOT inherited ----
        StringValidator sv = new StringValidator(3);
        System.out.println("\nStringValidator.isValid('hi'): " + sv.isValid("hi"));   // false
        System.out.println("StringValidator.isValid('hello'): " + sv.isValid("hello")); // true
        // sv.notNull() — COMPILE ERROR: static interface methods not inherited
        System.out.println("(Static methods accessed via Validator.notNull(), not via instance)");
    }
}
