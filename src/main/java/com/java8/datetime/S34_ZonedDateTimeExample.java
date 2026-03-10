package com.java8.datetime;

import java.time.*;
import java.util.Set;
import java.util.TreeSet;

/**
 * SNIPPET 34 - ZonedDateTime and ZoneId: Timezone-Aware Datetime
 *
 * ZonedDateTime = LocalDateTime + ZoneId. It handles timezone offsets,
 * DST (Daylight Saving Time) transitions, and cross-timezone arithmetic.
 *
 * Key interview points:
 *  - ZoneId.of("America/New_York") — IANA timezone IDs (preferred)
 *  - ZoneOffset.of("+05:30") — fixed offset (no DST)
 *  - ZonedDateTime.now(ZoneId) — current time in a specific timezone
 *  - Converting between timezones: withZoneSameInstant() vs withZoneSameLocal()
 *  - Instant represents a moment on the timeline (UTC epoch nanoseconds)
 */
public class S34_ZonedDateTimeExample {

    public static void main(String[] args) {

        // ---- 1. ZonedDateTime.now() — current time in default zone ----
        ZonedDateTime localNow = ZonedDateTime.now();
        System.out.println("Local now:    " + localNow);

        // ---- 2. ZonedDateTime in specific timezones ----
        ZoneId newYork  = ZoneId.of("America/New_York");
        ZoneId london   = ZoneId.of("Europe/London");
        ZoneId tokyo    = ZoneId.of("Asia/Tokyo");
        ZoneId india    = ZoneId.of("Asia/Kolkata");

        ZonedDateTime nyTime     = ZonedDateTime.now(newYork);
        ZonedDateTime londonTime = ZonedDateTime.now(london);
        ZonedDateTime tokyoTime  = ZonedDateTime.now(tokyo);

        System.out.println("\nNew York: " + nyTime);
        System.out.println("London:   " + londonTime);
        System.out.println("Tokyo:    " + tokyoTime);

        // ---- 3. Convert timezone: same instant, different zone ----
        // withZoneSameInstant: converts to new zone (changes wall-clock time)
        ZonedDateTime nyToTokyo = nyTime.withZoneSameInstant(tokyo);
        System.out.println("\nNY time in Tokyo: " + nyToTokyo);

        // ---- 4. withZoneSameLocal: keeps clock time, changes zone (different instant) ----
        ZonedDateTime sameLocalInIndia = nyTime.withZoneSameLocal(india);
        System.out.println("Same wall-clock in India: " + sameLocalInIndia);

        // ---- 5. ZonedDateTime arithmetic (accounts for DST) ----
        ZonedDateTime meeting = ZonedDateTime.of(2024, 3, 10, 9, 0, 0, 0, newYork);
        ZonedDateTime nextDay = meeting.plusDays(1);
        System.out.println("\nMeeting:   " + meeting);
        System.out.println("Next day:  " + nextDay);

        // ---- 6. Instant: UTC epoch-based moment in time ----
        Instant nowInstant = Instant.now();
        System.out.println("\nInstant now:     " + nowInstant);
        System.out.println("Epoch seconds:   " + nowInstant.getEpochSecond());

        // Convert Instant to ZonedDateTime
        ZonedDateTime fromInstant = nowInstant.atZone(tokyo);
        System.out.println("Instant in Tokyo: " + fromInstant);

        // ---- 7. ZoneOffset — fixed offset (no DST) ----
        ZoneOffset offset    = ZoneOffset.of("+05:30"); // India fixed offset
        OffsetDateTime ost   = OffsetDateTime.now(offset);
        System.out.println("\nIST offset time: " + ost);

        // ---- 8. List some available zone IDs ----
        Set<String> zones = new TreeSet<>(ZoneId.getAvailableZoneIds());
        System.out.println("\nSample zone IDs (first 5 America zones):");
        zones.stream()
             .filter(z -> z.startsWith("America/"))
             .limit(5)
             .forEach(z -> System.out.println("  " + z));
    }
}
