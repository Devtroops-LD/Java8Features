package com.java8.datetime;

import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

/**
 * SNIPPET 32 - LocalTime: Time without Date or Timezone
 *
 * LocalTime represents a time of day (hour-minute-second-nanosecond)
 * with no date or timezone. Immutable and thread-safe.
 *
 * Key interview points:
 *  - LocalTime.now() — current time
 *  - LocalTime.of(hour, minute, second) — specific time
 *  - LocalTime.parse("HH:mm:ss") — from string
 *  - Duration represents time-based amount (hours/minutes/seconds/nanos)
 *  - Duration.between() computes elapsed time between two LocalTimes
 *  - isBefore/isAfter for time comparisons
 */
public class S32_LocalTimeExample {

    public static void main(String[] args) throws InterruptedException {

        // ---- 1. Creating LocalTime ----
        LocalTime now = LocalTime.now();
        System.out.println("Now:             " + now);

        LocalTime specific = LocalTime.of(14, 30, 45);  // 2:30:45 PM
        System.out.println("Specific time:   " + specific);

        LocalTime parsed = LocalTime.parse("09:15:30");
        System.out.println("Parsed:          " + parsed);

        // ---- 2. Getting time parts ----
        System.out.println("\nHour:       " + now.getHour());
        System.out.println("Minute:     " + now.getMinute());
        System.out.println("Second:     " + now.getSecond());
        System.out.println("Nanosecond: " + now.getNano());

        // ---- 3. Time arithmetic ----
        LocalTime in2Hours  = now.plusHours(2);
        LocalTime in30Mins  = now.plusMinutes(30);
        LocalTime minus1Hr  = now.minusHours(1);
        System.out.println("\nIn 2 hours:     " + in2Hours);
        System.out.println("In 30 minutes:  " + in30Mins);
        System.out.println("1 hour ago:     " + minus1Hr);

        // ---- 4. Comparison ----
        LocalTime morning  = LocalTime.of(9, 0);
        LocalTime evening  = LocalTime.of(18, 0);
        System.out.println("\nmorning.isBefore(evening): " + morning.isBefore(evening)); // true
        System.out.println("evening.isAfter(morning):  " + evening.isAfter(morning));  // true

        // ---- 5. Duration: elapsed time ----
        LocalTime start = LocalTime.of(8, 30, 0);
        LocalTime end   = LocalTime.of(17, 45, 30);
        Duration workDay = Duration.between(start, end);
        System.out.println("\nWork duration:  " + workDay);             // PT9H15M30S
        System.out.println("Hours:          " + workDay.toHours());    // 9
        System.out.println("Minutes total:  " + workDay.toMinutes());  // 555
        System.out.println("Seconds total:  " + workDay.getSeconds()); // 33330

        // ---- 6. ChronoUnit for cleaner duration calculation ----
        long minutes = ChronoUnit.MINUTES.between(start, end);
        System.out.println("Minutes between: " + minutes); // 555

        // ---- 7. Constants: MIDNIGHT and NOON ----
        System.out.println("\nMidnight: " + LocalTime.MIDNIGHT); // 00:00
        System.out.println("Noon:     " + LocalTime.NOON);       // 12:00

        // ---- 8. Truncation — remove sub-minute precision ----
        LocalTime precise = LocalTime.of(10, 25, 47, 999_000_000);
        LocalTime truncToMin    = precise.truncatedTo(ChronoUnit.MINUTES);
        LocalTime truncToHour   = precise.truncatedTo(ChronoUnit.HOURS);
        System.out.println("\nPrecise:         " + precise);
        System.out.println("Truncate to min: " + truncToMin);
        System.out.println("Truncate to hr:  " + truncToHour);

        // ---- 9. Measuring elapsed wall-clock time ----
        LocalTime t1 = LocalTime.now();
        Thread.sleep(50); // simulate work
        LocalTime t2 = LocalTime.now();
        System.out.println("\nElapsed ms: " + Duration.between(t1, t2).toMillis());
    }
}
