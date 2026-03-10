package com.java8.datetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

/**
 * SNIPPET 33 - LocalDateTime: Date + Time without Timezone
 *
 * LocalDateTime combines LocalDate and LocalTime into a single object.
 * It represents a datetime like "2024-03-10T14:30:00" with no timezone.
 *
 * Key interview points:
 *  - Use LocalDateTime for local timestamps (no timezone concerns, e.g., event schedules)
 *  - Use ZonedDateTime when timezone matters (global appointments, logs)
 *  - Can be created from LocalDate + LocalTime or directly
 *  - Supports the same arithmetic as LocalDate and LocalTime
 *  - toLocalDate() and toLocalTime() extract the components
 */
public class S33_LocalDateTimeExample {

    public static void main(String[] args) {

        // ---- 1. Creating LocalDateTime ----
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Now:           " + now);

        LocalDateTime specific = LocalDateTime.of(2024, Month.JUNE, 15, 14, 30, 0);
        System.out.println("Specific:      " + specific);

        LocalDateTime parsed = LocalDateTime.parse("2024-09-01T09:00:00");
        System.out.println("Parsed:        " + parsed);

        // ---- 2. Build from LocalDate + LocalTime ----
        LocalDate date = LocalDate.of(2024, 12, 25);
        LocalTime time = LocalTime.of(10, 0, 0);
        LocalDateTime christmas = LocalDateTime.of(date, time);
        System.out.println("Christmas:     " + christmas);

        // ---- 3. Extracting date and time parts ----
        System.out.println("\nDate part:     " + now.toLocalDate());
        System.out.println("Time part:     " + now.toLocalTime());
        System.out.println("Year:          " + now.getYear());
        System.out.println("Month:         " + now.getMonth());
        System.out.println("Day:           " + now.getDayOfMonth());
        System.out.println("Hour:          " + now.getHour());
        System.out.println("Minute:        " + now.getMinute());

        // ---- 4. DateTime arithmetic ----
        LocalDateTime tomorrow  = now.plusDays(1);
        LocalDateTime nextHour  = now.plusHours(1);
        LocalDateTime lastWeek  = now.minusWeeks(1);
        System.out.println("\nTomorrow:      " + tomorrow);
        System.out.println("Next hour:     " + nextHour);
        System.out.println("Last week:     " + lastWeek);

        // ---- 5. Comparison ----
        LocalDateTime dt1 = LocalDateTime.of(2024, 1, 1, 8, 0);
        LocalDateTime dt2 = LocalDateTime.of(2024, 1, 1, 18, 0);
        System.out.println("\ndt1 before dt2: " + dt1.isBefore(dt2)); // true
        System.out.println("dt1 after dt2:  " + dt1.isAfter(dt2));  // false

        // ---- 6. Practical: calculate meeting end time ----
        LocalDateTime meetingStart = LocalDateTime.of(2024, 3, 10, 9, 0);
        int durationMinutes = 90;
        LocalDateTime meetingEnd = meetingStart.plusMinutes(durationMinutes);
        System.out.println("\nMeeting start: " + meetingStart);
        System.out.println("Meeting end:   " + meetingEnd);

        // ---- 7. isEqual vs equals for LocalDateTime comparison ----
        LocalDateTime a = LocalDateTime.of(2024, 1, 1, 12, 0);
        LocalDateTime b = LocalDateTime.of(2024, 1, 1, 12, 0);
        System.out.println("\na.isEqual(b): " + a.isEqual(b)); // true
        System.out.println("a.equals(b):  " + a.equals(b));   // true

        // ---- 8. withHour/withDayOfMonth to replace fields ----
        LocalDateTime adjusted = now.withHour(9).withMinute(0).withSecond(0).withNano(0);
        System.out.println("\nAdjusted to 9AM today: " + adjusted);
    }
}
