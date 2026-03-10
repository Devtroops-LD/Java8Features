package com.java8.defaultstatic;

import java.util.Arrays;
import java.util.List;

/**
 * SNIPPET 45 - Default Methods vs Abstract Classes
 *
 * Java 8 default methods blur the line between interfaces and abstract classes.
 * This snippet highlights the key differences to ace common interview questions.
 *
 * Key differences:
 * ┌──────────────────────────┬──────────────────────────┬──────────────────────┐
 * │ Feature                  │ Interface (default)       │ Abstract Class       │
 * ├──────────────────────────┼──────────────────────────┼──────────────────────┤
 * │ State (fields)           │ Only constants (static)   │ Instance fields ✓    │
 * │ Constructors             │ Not allowed               │ Allowed ✓            │
 * │ Multiple inheritance     │ Allowed ✓                 │ Only one parent      │
 * │ Access modifiers         │ Public only (default)     │ Any modifier         │
 * │ Implementation           │ Default methods           │ Regular methods      │
 * │ When to use              │ Defines a capability/role │ Defines a type       │
 * └──────────────────────────┴──────────────────────────┴──────────────────────┘
 *
 * Key interview points:
 *  - Interface: "can-do" relationship (Serializable, Comparable, Runnable)
 *  - Abstract class: "is-a" relationship (Animal, Shape, Vehicle)
 *  - Default methods cannot access instance state (no instance fields in interfaces)
 *  - Use abstract class when you need constructors, state, or protected methods
 */
public class S45_DefaultVsAbstract {

    // ---- INTERFACE with default methods (no state) ----
    interface Drawable {
        void draw();  // abstract

        default void drawWithBorder() {
            System.out.println("--- border ---");
            draw();
            System.out.println("--- border ---");
        }

        // Cannot have: int x; (not allowed — only static final constants)
        // Cannot have: private int color; (fields)
    }

    interface Resizable {
        void resize(double factor);

        default void doubleSize() { resize(2.0); }
        default void halveSize()  { resize(0.5); }
    }

    // Class can implement MULTIPLE interfaces with default methods
    static class Circle implements Drawable, Resizable {
        private double radius;
        Circle(double radius) { this.radius = radius; }

        @Override public void draw()               { System.out.println("Drawing circle (r=" + radius + ")"); }
        @Override public void resize(double factor) { this.radius *= factor; System.out.println("Resized to r=" + radius); }
    }

    // ---- ABSTRACT CLASS with state ----
    static abstract class Shape {
        // Abstract classes CAN have instance state
        protected String color;
        protected int x, y;  // position

        // Abstract classes CAN have constructors
        Shape(String color, int x, int y) {
            this.color = color; this.x = x; this.y = y;
        }

        // Regular abstract method
        abstract double area();

        // Concrete method using instance state
        void printInfo() {
            System.out.println("Shape at (" + x + "," + y + ") color=" + color + " area=" + String.format("%.2f", area()));
        }
    }

    static class Rectangle extends Shape {
        private double width, height;
        Rectangle(String color, int x, int y, double w, double h) {
            super(color, x, y);
            this.width = w; this.height = h;
        }
        @Override public double area() { return width * height; }
    }

    public static void main(String[] args) {

        // ---- Interface: multiple capabilities, no state ----
        Circle circle = new Circle(5.0);
        circle.draw();
        circle.drawWithBorder();  // default
        circle.doubleSize();      // default
        circle.draw();

        // ---- Abstract class: is-a relationship with state ----
        System.out.println();
        Rectangle rect = new Rectangle("red", 10, 20, 4.0, 6.0);
        rect.printInfo();

        // ---- When to choose ----
        System.out.println("\n=== When to Use Each ===");
        System.out.println("Use Interface when:");
        System.out.println("  - Defining a contract/capability (Drawable, Sortable, Printable)");
        System.out.println("  - Need multiple inheritance of behavior");
        System.out.println("  - No shared state needed");

        System.out.println("\nUse Abstract Class when:");
        System.out.println("  - Sharing state/fields among related types");
        System.out.println("  - Need constructor initialization logic");
        System.out.println("  - Protected/package-private method access needed");
        System.out.println("  - Template Method pattern with shared algorithm skeleton");
    }
}
