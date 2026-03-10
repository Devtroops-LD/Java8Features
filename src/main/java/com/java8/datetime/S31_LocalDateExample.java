package com.java8.datetime;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * SNIPPET 31 - LocalDate: Date without Time or Timezone
 *
 * LocalDate represents a date (year-month-day) with no time or timezone.
 * It is immutable and thread-safe.
 *
 * Key interview points:
 *  - LocalDate.now() — today's date
 *  - LocalDate.of(year, month, day) — specific date
 *  - LocalDate.parse("yyyy-MM-dd") — from string
 *  - plusDays/Weeks/Months/Years and minusDays/etc — date arithmetic
 *  - Period represents date-based amount of time (days/months/years)
 *  - TemporalAdjusters for "next Monday", "last day of month", etc.
 */
public class S31_LocalDateExample {

    public static void main(String[] args) {

        // ---- 1. Creating LocalDate ----
        LocalDate today = LocalDate.now();
        System.out.println("Today:           " + today);

        LocalDate specific = LocalDate.of(2024, Month.JANUARY, 15);
        System.out.println("Specific date:   " + specific);

        LocalDate parsed = LocalDate.parse("2024-06-20");
        System.out.println("Parsed:          " + parsed);

        // ---- 2. Getting date parts ----
        System.out.println("\nYear:       " + today.getYear());
        System.out.println("Month:      " + today.getMonth());         // MARCH
        System.out.println("MonthValue: " + today.getMonthValue());    // 3
        System.out.println("Day:        " + today.getDayOfMonth());
        System.out.println("DayOfWeek:  " + today.getDayOfWeek());     // MONDAY etc.
        System.out.println("DayOfYear:  " + today.getDayOfYear());

        // ---- 3. Date arithmetic (LocalDate is immutable — returns new instance) ----
        LocalDate nextWeek    = today.plusWeeks(1);
        LocalDate lastMonth   = today.minusMonths(1);
        LocalDate nextYear    = today.plusYears(1);
        System.out.println("\nNext week:    " + nextWeek);
        System.out.println("Last month:   " + lastMonth);
        System.out.println("Next year:    " + nextYear);

        // ---- 4. Period: difference between two dates ----
        LocalDate birthday = LocalDate.of(1990, Month.MARCH, 15);
        Period age = Period.between(birthday, today);
        System.out.println("\nAge: " + age.getYears() + " years, "
                           + age.getMonths() + " months, "
                           + age.getDays() + " days");

        // ---- 5. Days between two dates using ChronoUnit ----
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end   = LocalDate.of(2024, 12, 31);
        long daysBetween = ChronoUnit.DAYS.between(start, end);
        System.out.println("\nDays in 2024: " + daysBetween);

        // ---- 6. Comparison methods ----
        LocalDate date1 = LocalDate.of(2024, 3, 1);
        LocalDate date2 = LocalDate.of(2024, 6, 1);
        System.out.println("\ndate1.isBefore(date2): " + date1.isBefore(date2)); // true
        System.out.println("date1.isAfter(date2):  " + date1.isAfter(date2));  // false
        System.out.println("date1.isEqual(date2):  " + date1.isEqual(date2));  // false

        // ---- 7. TemporalAdjusters: next Monday, last day of month ----
        LocalDate nextMonday    = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        LocalDate firstDayOfNextMonth = today.with(TemporalAdjusters.firstDayOfNextMonth());
        System.out.println("\nNext Monday:         " + nextMonday);
        System.out.println("Last day of month:   " + lastDayOfMonth);
        System.out.println("First of next month: " + firstDayOfNextMonth);

        // ---- 8. isLeapYear() ----
        System.out.println("\n2024 is leap year: " + LocalDate.of(2024, 1, 1).isLeapYear());
        System.out.println("2023 is leap year: " + LocalDate.of(2023, 1, 1).isLeapYear());
    }
}
