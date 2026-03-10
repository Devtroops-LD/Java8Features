package com.java8.collectors;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SNIPPET 39 - Collectors.partitioningBy()
 *
 * partitioningBy() splits stream elements into exactly two groups:
 *  - true group: elements matching the predicate
 *  - false group: elements NOT matching the predicate
 * Result is always Map<Boolean, List<T>> (or Map<Boolean, R> with downstream).
 *
 * Key interview points:
 *  - Always produces both keys (true AND false), even if one group is empty
 *  - More efficient than groupingBy when splitting by a boolean condition
 *  - Can use a downstream collector for further aggregation in each partition
 *  - Common use: pass/fail, active/inactive, valid/invalid
 */
public class S39_CollectorsPartitioningBy {

    static class Employee {
        String name;
        boolean active;
        int salary;
        String dept;
        Employee(String name, boolean active, int salary, String dept) {
            this.name = name; this.active = active; this.salary = salary; this.dept = dept;
        }
        @Override public String toString() { return name + "(active=" + active + ", $" + salary + ")"; }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice",   true,  95000, "Engineering"),
            new Employee("Bob",     false, 72000, "Marketing"),
            new Employee("Charlie", true,  88000, "Engineering"),
            new Employee("Diana",   true,  65000, "HR"),
            new Employee("Eve",     false, 78000, "Marketing"),
            new Employee("Frank",   true, 102000, "Engineering")
        );

        // ---- 1. Basic partitioningBy: active vs inactive ----
        Map<Boolean, List<Employee>> activePartition = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.active));
        System.out.println("=== Active / Inactive ===");
        System.out.println("Active:   " + activePartition.get(true));
        System.out.println("Inactive: " + activePartition.get(false));

        // ---- 2. partitioningBy with downstream: count each partition ----
        Map<Boolean, Long> countActive = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.active, Collectors.counting()));
        System.out.println("\nActive count:   " + countActive.get(true));
        System.out.println("Inactive count: " + countActive.get(false));

        // ---- 3. Partition high earners vs low earners ----
        Map<Boolean, List<String>> salaryPartition = employees.stream()
            .collect(Collectors.partitioningBy(
                e -> e.salary >= 90000,
                Collectors.mapping(e -> e.name, Collectors.toList())
            ));
        System.out.println("\n=== Salary >= 90k ===");
        System.out.println("High earners: " + salaryPartition.get(true));
        System.out.println("Low earners:  " + salaryPartition.get(false));

        // ---- 4. Partition numbers: even vs odd ----
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> evenOdd = numbers.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("\n=== Even / Odd ===");
        System.out.println("Even: " + evenOdd.get(true));
        System.out.println("Odd:  " + evenOdd.get(false));

        // ---- 5. Partition + downstream statistics ----
        Map<Boolean, DoubleSummaryStatistics> salaryStats = employees.stream()
            .collect(Collectors.partitioningBy(
                e -> e.active,
                Collectors.summarizingDouble(e -> e.salary)
            ));
        System.out.println("\n=== Salary Stats by Active Status ===");
        salaryStats.forEach((active, stats) -> {
            System.out.printf("Active=%b | count=%d, avg=$%.0f, total=$%.0f%n",
                active, stats.getCount(), stats.getAverage(), stats.getSum());
        });

        // ---- 6. Validate a list of strings (empty group guaranteed) ----
        List<String> emails = Arrays.asList("alice@test.com", "invalid", "bob@test.com", "", "charlie@test.com");
        Map<Boolean, List<String>> emailValidation = emails.stream()
            .collect(Collectors.partitioningBy(e -> e.contains("@") && !e.isBlank()));
        System.out.println("\n=== Email Validation ===");
        System.out.println("Valid:   " + emailValidation.get(true));
        System.out.println("Invalid: " + emailValidation.get(false));
    }
}
