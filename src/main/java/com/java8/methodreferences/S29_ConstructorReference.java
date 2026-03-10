package com.java8.methodreferences;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * SNIPPET 29 - Constructor References (ClassName::new)
 *
 * A constructor reference creates a new object using an existing constructor.
 * It works like a method reference but invokes a constructor.
 *
 * Syntax: ClassName::new
 * Equivalent lambda: (args) -> new ClassName(args)
 *
 * Key interview points:
 *  - No-arg constructor matches Supplier<T>
 *  - One-arg constructor matches Function<T, R>
 *  - Two-arg constructor matches BiFunction<T, U, R>
 *  - Array constructor: int[]::new matches IntFunction<int[]>
 *  - Commonly used with Stream.map() to convert one type to another
 */
public class S29_ConstructorReference {

    static class Point {
        double x, y;
        Point() { this.x = 0; this.y = 0; }
        Point(double x, double y) { this.x = x; this.y = y; }
        @Override public String toString() { return "Point(" + x + ", " + y + ")"; }
    }

    static class Person {
        String name;
        Person(String name) { this.name = name; }
        @Override public String toString() { return "Person{" + name + "}"; }
    }

    static class FullPerson {
        String firstName, lastName;
        FullPerson(String firstName, String lastName) {
            this.firstName = firstName; this.lastName = lastName;
        }
        @Override public String toString() { return firstName + " " + lastName; }
    }

    public static void main(String[] args) {

        // ---- 1. No-arg constructor reference with Supplier ----
        Supplier<Point> pointFactory = Point::new; // () -> new Point()
        Point origin = pointFactory.get();
        System.out.println("Origin: " + origin); // Point(0.0, 0.0)

        Supplier<List<String>> listFactory = java.util.ArrayList::new;
        List<String> list = listFactory.get();
        list.add("Java8");
        System.out.println("List: " + list);

        // ---- 2. One-arg constructor reference with Function ----
        Function<String, Person> personBuilder = Person::new; // s -> new Person(s)
        Person alice = personBuilder.apply("Alice");
        System.out.println("Person: " + alice);

        // ---- 3. Constructor reference in Stream.map() ----
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<Person> persons = names.stream()
                                    .map(Person::new) // maps String -> Person
                                    .collect(Collectors.toList());
        System.out.println("Persons: " + persons);

        // ---- 4. Two-arg constructor reference with BiFunction ----
        BiFunction<String, String, FullPerson> fullPersonBuilder = FullPerson::new;
        FullPerson fp = fullPersonBuilder.apply("John", "Doe");
        System.out.println("FullPerson: " + fp);

        // ---- 5. Array constructor reference ----
        // int[]::new creates an int array of a given size
        java.util.function.IntFunction<String[]> strArrayMaker = String[]::new;
        String[] strArray = strArrayMaker.apply(5); // new String[5]
        Arrays.fill(strArray, "Java");
        System.out.println("String array: " + Arrays.toString(strArray));

        // ---- 6. Stream.toArray() with constructor reference ----
        String[] wordsArray = names.stream()
                                   .toArray(String[]::new); // preferred way to get array from stream
        System.out.println("Words array: " + Arrays.toString(wordsArray));

        // ---- 7. Using constructor reference as a factory pattern ----
        System.out.println("\n=== Factory Pattern ===");
        Stream.of("London", "Paris", "Tokyo")
              .map(city -> new Person(city))  // lambda
              .forEach(System.out::println);

        Stream.of("Berlin", "Sydney", "Dubai")
              .map(Person::new)               // constructor reference (cleaner)
              .forEach(System.out::println);
    }
}
