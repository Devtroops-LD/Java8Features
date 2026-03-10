package com.java8.lambdas;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * SNIPPET 03 - Sorting with Lambda and Comparator
 *
 * Comparator is a classic functional interface. Java 8 enhanced it with
 * several static/default helper methods like comparing(), thenComparing(),
 * reversed() — very powerful for multi-field sorting.
 *
 * Key interview points:
 *  - Comparator.comparing() creates a comparator from a key extractor
 *  - thenComparing() chains comparators for multi-level sort
 *  - reversed() flips the sort order
 *  - nullsFirst/nullsLast handle null-safe sorting
 */
public class S03_LambdaComparator {

    static class Employee {
        String name;
        String department;
        int salary;

        Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " [" + department + ", $" + salary + "]";
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice",   "Engineering", 90000),
            new Employee("Bob",     "Marketing",   70000),
            new Employee("Charlie", "Engineering", 85000),
            new Employee("Diana",   "Marketing",   75000),
            new Employee("Eve",     "Engineering", 90000)
        );

        // ---- 1. Sort by salary using lambda ----
        employees.sort((e1, e2) -> e1.salary - e2.salary);
        System.out.println("=== Sorted by salary (lambda) ===");
        employees.forEach(System.out::println);

        // ---- 2. Sort by name using Comparator.comparing() ----
        employees.sort(Comparator.comparing(e -> e.name));
        System.out.println("\n=== Sorted by name (Comparator.comparing) ===");
        employees.forEach(System.out::println);

        // ---- 3. Sort by department then by salary descending ----
        employees.sort(Comparator.comparing((Employee e) -> e.department)
                                 .thenComparing(Comparator.comparingInt((Employee e) -> e.salary).reversed()));
        System.out.println("\n=== Sorted by dept, then salary desc ===");
        employees.forEach(System.out::println);

        // ---- 4. Reversed comparator ----
        employees.sort(Comparator.comparing((Employee e) -> e.name).reversed());
        System.out.println("\n=== Sorted by name reversed ===");
        employees.forEach(System.out::println);

        // ---- 5. Null-safe sorting with nullsLast ----
        List<String> withNulls = Arrays.asList("Banana", null, "Apple", null, "Cherry");
        withNulls.sort(Comparator.nullsLast(Comparator.naturalOrder()));
        System.out.println("\n=== Null-safe sort (nullsLast) ===");
        withNulls.forEach(System.out::println);
    }
}
