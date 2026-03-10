package com.java8.datetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

/**
 * SNIPPET 35 - DateTimeFormatter: Formatting and Parsing Dates
 *
 * DateTimeFormatter is the Java 8 replacement for the old (not thread-safe)
 * SimpleDateFormat. It is immutable and thread-safe.
 *
 * Key interview points:
 *  - DateTimeFormatter.ofPattern() — custom patterns
 *  - DateTimeFormatter.ISO_* — predefined ISO formats
 *  - DateTimeFormatter.ofLocalizedDate() — locale-aware formatting
 *  - format() converts datetime to String; parse() converts String to datetime
 *  - SimpleDateFormat is NOT thread-safe; DateTimeFormatter IS thread-safe
 */
public class S35_DateTimeFormatter {

    public static void main(String[] args) {

        LocalDate     date     = LocalDate.of(2024, 3, 15);
        LocalTime     time     = LocalTime.of(14, 30, 45);
        LocalDateTime dateTime = LocalDateTime.of(date, time);

        // ---- 1. Predefined ISO formatters ----
        System.out.println("ISO_LOCAL_DATE:      " + DateTimeFormatter.ISO_LOCAL_DATE.format(date));
        System.out.println("ISO_LOCAL_TIME:      " + DateTimeFormatter.ISO_LOCAL_TIME.format(time));
        System.out.println("ISO_LOCAL_DATE_TIME: " + DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(dateTime));

        // ---- 2. Custom pattern formatting ----
        DateTimeFormatter custom1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter custom2 = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        DateTimeFormatter custom3 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter custom4 = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy"); // day name + month name

        System.out.println("\n=== Custom Formats ===");
        System.out.println(custom1.format(date));    // 15/03/2024
        System.out.println(custom2.format(date));    // Mar 15, 2024
        System.out.println(custom3.format(dateTime)); // 2024-03-15 14:30:45
        System.out.println(custom4.format(date));    // Friday, March 15, 2024

        // ---- 3. Locale-aware formatting ----
        DateTimeFormatter frenchFormatter = DateTimeFormatter
            .ofLocalizedDate(FormatStyle.LONG)
            .withLocale(Locale.FRENCH);

        DateTimeFormatter germanFormatter = DateTimeFormatter
            .ofLocalizedDate(FormatStyle.FULL)
            .withLocale(Locale.GERMAN);

        System.out.println("\n=== Locale-Aware ===");
        System.out.println("French:  " + frenchFormatter.format(date));
        System.out.println("German:  " + germanFormatter.format(date));

        // ---- 4. Parsing: String -> LocalDate / LocalDateTime ----
        System.out.println("\n=== Parsing ===");
        LocalDate parsedDate = LocalDate.parse("15/03/2024", custom1);
        System.out.println("Parsed date:  " + parsedDate);

        LocalDate parsedISO = LocalDate.parse("2024-06-01"); // uses ISO_LOCAL_DATE by default
        System.out.println("Parsed ISO:   " + parsedISO);

        LocalDateTime parsedDateTime = LocalDateTime.parse("2024-03-15 14:30:45", custom3);
        System.out.println("Parsed dt:    " + parsedDateTime);

        // ---- 5. ZonedDateTime formatting ----
        ZonedDateTime zdt = ZonedDateTime.now(ZoneId.of("America/New_York"));
        DateTimeFormatter zdtFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        System.out.println("\nZoned datetime: " + zdtFormat.format(zdt));

        // ---- 6. DateTimeFormatter is thread-safe — safe to use as a constant ----
        // (Unlike SimpleDateFormat which must be created per-thread or synchronized)
        final DateTimeFormatter SAFE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
        System.out.println("\nThread-safe format: " + SAFE_FORMATTER.format(date)); // 20240315

        // ---- 7. FormatStyle options: SHORT, MEDIUM, LONG, FULL ----
        System.out.println("\n=== FormatStyle ===");
        for (FormatStyle style : FormatStyle.values()) {
            String formatted = DateTimeFormatter.ofLocalizedDateTime(style, style)
                .withLocale(Locale.ENGLISH)
                .format(dateTime);
            System.out.println(style + ": " + formatted);
        }
    }
}
