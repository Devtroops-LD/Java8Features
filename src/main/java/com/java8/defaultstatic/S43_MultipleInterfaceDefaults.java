package com.java8.defaultstatic;

/**
 * SNIPPET 43 - Diamond Problem: Multiple Interfaces with Same Default Method
 *
 * When a class implements two interfaces that both define the same default method,
 * a compile error occurs unless the class explicitly resolves the conflict.
 *
 * Java 8 Resolution Rules (in priority order):
 *  1. Classes > Interfaces — a class method always wins over an interface default
 *  2. Most specific interface wins — a sub-interface default beats a super-interface default
 *  3. If still ambiguous — implementing class MUST override and resolve manually
 *
 * Key interview points:
 *  - This is the "diamond problem" in Java
 *  - Resolution is mandatory by the compiler — won't compile until resolved
 *  - Use InterfaceName.super.methodName() to call a specific interface's default
 */
public class S43_MultipleInterfaceDefaults {

    interface Flyable {
        default String move() {
            return "Flyable: flying through air";
        }
        default String describe() { return "I can fly"; }
    }

    interface Swimmable {
        default String move() {
            return "Swimmable: swimming through water";
        }
        default String describe() { return "I can swim"; }
    }

    // ---- Class that resolves both conflicting defaults ----
    static class Duck implements Flyable, Swimmable {

        // MUST override move() — compiler will error otherwise
        @Override
        public String move() {
            // Can choose one:
            return Flyable.super.move() + " AND " + Swimmable.super.move();
        }

        // MUST override describe() as well
        @Override
        public String describe() {
            return "Duck: " + Flyable.super.describe() + ", " + Swimmable.super.describe();
        }
    }

    // ---- Class inheriting from another class (class beats interface) ----
    static class Bird {
        public String move() { return "Bird class: flapping wings"; }
    }

    // Bird's move() WINS over Flyable's default (class > interface rule)
    static class Parrot extends Bird implements Flyable {
        // No override needed — Bird.move() automatically takes priority
    }

    // ---- Sub-interface wins over parent interface ----
    interface FastFlyable extends Flyable {
        // Overrides the parent default
        @Override
        default String move() {
            return "FastFlyable: supersonic flight";
        }
    }

    static class Eagle implements FastFlyable {
        // FastFlyable.move() is used — more specific sub-interface wins
    }

    public static void main(String[] args) {

        // ---- 1. Duck resolves the diamond problem explicitly ----
        Duck duck = new Duck();
        System.out.println("Duck move():     " + duck.move());
        System.out.println("Duck describe(): " + duck.describe());

        // ---- 2. Class method wins over interface default ----
        Parrot parrot = new Parrot();
        System.out.println("\nParrot move():   " + parrot.move()); // Bird class method wins

        // ---- 3. More specific sub-interface wins ----
        Eagle eagle = new Eagle();
        System.out.println("Eagle move():    " + eagle.move()); // FastFlyable wins over Flyable

        // ---- 4. Calling via interface reference ----
        Flyable flyable = new Duck();
        System.out.println("\nVia Flyable ref: " + flyable.move());

        Swimmable swimmable = new Duck();
        System.out.println("Via Swimmable ref: " + swimmable.move());
    }
}
