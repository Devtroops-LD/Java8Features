package com.java8.defaultstatic;

/**
 * SNIPPET 41 - Default Methods in Interfaces
 *
 * Java 8 allows interfaces to have concrete method implementations
 * using the 'default' keyword. This enables backward-compatible API evolution.
 *
 * Key interview points:
 *  - Default methods have a body — implementing classes inherit them automatically
 *  - Added to existing interfaces (e.g., Iterable.forEach, Collection.stream) without
 *    breaking existing implementations
 *  - Implementing class can override a default method
 *  - Solves the "interface evolution" problem without breaking existing code
 *  - NOT the same as abstract methods — default methods are optional to override
 */
public class S41_DefaultMethods {

    // Interface with default methods
    interface Vehicle {
        // Abstract method — must be implemented
        String getFuelType();
        String getBrand();

        // Default method — optional to override
        default void start() {
            System.out.println(getBrand() + " is starting with " + getFuelType() + " engine");
        }

        default void stop() {
            System.out.println(getBrand() + " has stopped");
        }

        default String getDescription() {
            return "Vehicle: " + getBrand() + " | Fuel: " + getFuelType();
        }
    }

    // Implements Vehicle but does NOT override default methods
    static class Car implements Vehicle {
        private String brand;
        Car(String brand) { this.brand = brand; }

        @Override public String getFuelType() { return "Gasoline"; }
        @Override public String getBrand()    { return brand; }
        // start(), stop(), getDescription() are inherited as-is
    }

    // Overrides one default method
    static class ElectricCar implements Vehicle {
        private String brand;
        ElectricCar(String brand) { this.brand = brand; }

        @Override public String getFuelType() { return "Electric"; }
        @Override public String getBrand()    { return brand; }

        // Overrides the default start() behavior
        @Override
        public void start() {
            System.out.println(getBrand() + " silently starts (electric)");
        }
    }

    // Class can also call the interface's default via super
    static class HybridCar implements Vehicle {
        private String brand;
        HybridCar(String brand) { this.brand = brand; }

        @Override public String getFuelType() { return "Hybrid"; }
        @Override public String getBrand()    { return brand; }

        @Override
        public void start() {
            Vehicle.super.start(); // call interface default
            System.out.println("  (Switching to electric mode when possible)");
        }
    }

    public static void main(String[] args) {

        Car gasoline = new Car("Toyota");
        ElectricCar ev = new ElectricCar("Tesla");
        HybridCar hybrid = new HybridCar("Toyota Prius");

        System.out.println("=== Car (inherits defaults) ===");
        gasoline.start();
        gasoline.stop();
        System.out.println(gasoline.getDescription());

        System.out.println("\n=== ElectricCar (overrides start) ===");
        ev.start();
        ev.stop(); // uses default
        System.out.println(ev.getDescription());

        System.out.println("\n=== HybridCar (calls super.default) ===");
        hybrid.start();
    }
}
