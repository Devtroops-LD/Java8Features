package com.java8.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * SNIPPET 36 - Collectors.joining() and StringJoiner
 *
 * Collectors.joining() concatenates stream elements into a single String.
 * StringJoiner (also Java 8) builds delimited strings without streams.
 *
 * Key interview points:
 *  - joining(): concatenate with no delimiter
 *  - joining(delimiter): with delimiter
 *  - joining(delimiter, prefix, suffix): with wrapper
 *  - StringJoiner is the underlying implementation used by joining()
 *  - Useful for CSV, SQL IN clauses, display lists, etc.
 */
public class S36_CollectorsJoining {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList("Java", "Python", "Go", "Kotlin", "Rust");

        // ---- 1. joining(): no delimiter ----
        String concatenated = languages.stream().collect(Collectors.joining());
        System.out.println("No delimiter:   " + concatenated); // JavaPythonGoKotlinRust

        // ---- 2. joining(delimiter) ----
        String csv = languages.stream().collect(Collectors.joining(", "));
        System.out.println("CSV:            " + csv); // Java, Python, Go, Kotlin, Rust

        // ---- 3. joining(delimiter, prefix, suffix) ----
        String sqlIn = languages.stream().collect(Collectors.joining("', '", "('", "')"));
        System.out.println("SQL IN clause:  " + sqlIn); // ('Java', 'Python', ...)

        String htmlList = languages.stream()
                                   .collect(Collectors.joining("</li><li>", "<ul><li>", "</li></ul>"));
        System.out.println("HTML list:      " + htmlList);

        // ---- 4. Joining after map transformation ----
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        String squaresList = numbers.stream()
                                    .map(n -> String.valueOf(n * n))
                                    .collect(Collectors.joining(" | "));
        System.out.println("Squares:        " + squaresList); // 1 | 4 | 9 | 16 | 25

        // ---- 5. StringJoiner — without streams ----
        StringJoiner joiner = new StringJoiner(", ", "[", "]");
        joiner.add("Alice");
        joiner.add("Bob");
        joiner.add("Charlie");
        System.out.println("\nStringJoiner:   " + joiner); // [Alice, Bob, Charlie]

        // ---- 6. StringJoiner.merge() — combine two joiners ----
        StringJoiner j1 = new StringJoiner(", ");
        j1.add("one"); j1.add("two");

        StringJoiner j2 = new StringJoiner(", ");
        j2.add("three"); j2.add("four");

        j1.merge(j2); // appends j2's contents to j1
        System.out.println("Merged:         " + j1); // one, two, three, four

        // ---- 7. StringJoiner setEmptyValue() ----
        StringJoiner empty = new StringJoiner(", ");
        empty.setEmptyValue("(none)");
        System.out.println("Empty joiner:   " + empty); // (none)

        // ---- 8. Practical: build a query string ----
        List<String> params = Arrays.asList("name=Alice", "age=30", "dept=Engineering");
        String queryString = params.stream().collect(Collectors.joining("&", "?", ""));
        System.out.println("\nQuery string:   " + queryString); // ?name=Alice&age=30&dept=Engineering
    }
}
