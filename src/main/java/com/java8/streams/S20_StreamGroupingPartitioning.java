package com.java8.streams;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 20 - Stream groupingBy() and partitioningBy()
 *
 * These powerful collectors split stream elements into groups:
 *  - groupingBy: groups elements by a classifier function (produces Map<K, List<V>>)
 *  - partitioningBy: splits into exactly two groups — true / false
 *
 * Key interview points:
 *  - groupingBy is the Stream equivalent of SQL GROUP BY
 *  - Multi-level grouping is possible with downstream collectors
 *  - partitioningBy always produces a Map<Boolean, List<T>>
 *  - Combine with counting(), summingInt(), mapping() for aggregation
 */
public class S20_StreamGroupingPartitioning {

    static class Employee {
        String name;
        String dept;
        int salary;
        Employee(String name, String dept, int salary) {
            this.name = name; this.dept = dept; this.salary = salary;
        }
        @Override public String toString() { return name + "($" + salary + ")"; }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice",   "Engineering", 95000),
            new Employee("Bob",     "Marketing",   72000),
            new Employee("Charlie", "Engineering", 88000),
            new Employee("Diana",   "HR",          65000),
            new Employee("Eve",     "Marketing",   78000),
            new Employee("Frank",   "Engineering", 102000),
            new Employee("Grace",   "HR",          70000)
        );

        // ---- 1. groupingBy: group employees by department ----
        Map<String, List<Employee>> byDept = employees.stream()
                                                      .collect(Collectors.groupingBy(e -> e.dept));
        System.out.println("=== Group by Department ===");
        byDept.forEach((dept, emps) -> System.out.println(dept + ": " + emps));

        // ---- 2. groupingBy + counting(): count per department ----
        Map<String, Long> countByDept = employees.stream()
                                                 .collect(Collectors.groupingBy(
                                                     e -> e.dept,
                                                     Collectors.counting()
                                                 ));
        System.out.println("\n=== Count per Department ===");
        countByDept.forEach((dept, count) -> System.out.println(dept + ": " + count));

        // ---- 3. groupingBy + averagingInt(): avg salary per department ----
        Map<String, Double> avgSalary = employees.stream()
                                                 .collect(Collectors.groupingBy(
                                                     e -> e.dept,
                                                     Collectors.averagingInt(e -> e.salary)
                                                 ));
        System.out.println("\n=== Avg Salary per Department ===");
        avgSalary.forEach((dept, avg) -> System.out.printf("%s: $%.0f%n", dept, avg));

        // ---- 4. groupingBy + mapping(): extract only names per department ----
        Map<String, List<String>> namesByDept = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.mapping(e -> e.name, Collectors.toList())
            ));
        System.out.println("\n=== Names per Department ===");
        namesByDept.forEach((dept, names) -> System.out.println(dept + ": " + names));

        // ---- 5. partitioningBy: partition into high/low earners ----
        Map<Boolean, List<Employee>> partitioned = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.salary >= 80000));
        System.out.println("\n=== Partition by Salary >= 80000 ===");
        System.out.println("High earners: " + partitioned.get(true));
        System.out.println("Low earners:  " + partitioned.get(false));

        // ---- 6. Multi-level grouping: dept -> salary bracket ----
        Map<String, Map<String, List<Employee>>> multiLevel = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.groupingBy(e -> e.salary >= 80000 ? "Senior" : "Junior")
            ));
        System.out.println("\n=== Multi-Level Grouping ===");
        multiLevel.forEach((dept, levels) -> {
            System.out.println(dept + ":");
            levels.forEach((level, emps) -> System.out.println("  " + level + ": " + emps));
        });
    }
}
