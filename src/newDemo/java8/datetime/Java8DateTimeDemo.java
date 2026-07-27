package newDemo.java8.datetime;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 * Presentation demo for Java 8 Date/Time API. It contrasts old Date/Calendar usage with LocalDate, Instant, Duration, and ZonedDateTime.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - oldDateAndCalendar(): shows old Date and Calendar date handling.
 * - localDate(): shows LocalDate for calendar dates.
 * - instantAndDuration(): shows Instant and Duration for machine time measurement.
 * - zonedDateTime(): shows ZonedDateTime for region-aware scheduling.
 * - doTinyWork(): performs a tiny operation so Duration has something to measure.
 */
public class Java8DateTimeDemo {

    public static void main(String[] args) {
        oldDateAndCalendar();
        localDate();
        instantAndDuration();
        zonedDateTime();
    }

    private static void oldDateAndCalendar() {
        System.out.println("=== 1. Before Java 8: Date and Calendar ===");

        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        calendar.add(Calendar.DAY_OF_MONTH, 7);

        System.out.println("Now:       " + now);
        System.out.println("Next week: " + calendar.getTime());
        System.out.println();
    }

    private static void localDate() {
        System.out.println("=== 2. Java 8: LocalDate ===");

        LocalDate today = LocalDate.of(2026, 3, 17);
        LocalDate nextWeek = today.plusDays(7);

        System.out.println("Today:     " + today);
        System.out.println("Next week: " + nextWeek);
        System.out.println();
    }

    private static void instantAndDuration() {
        System.out.println("=== 3. Java 8: Instant and Duration ===");

        Instant start = Instant.now();
        doTinyWork();
        Instant finish = Instant.now();

        Duration duration = Duration.between(start, finish);
        System.out.println("Operation took " + duration.toMillis() + " ms");
        System.out.println();
    }

    private static void zonedDateTime() {
        System.out.println("=== 4. Java 8: ZonedDateTime ===");

        ZonedDateTime helsinkiMeeting = ZonedDateTime.of(
                LocalDateTime.of(2026, 3, 17, 10, 0),
                ZoneId.of("Europe/Helsinki")
        );

        ZonedDateTime newYorkMeeting = helsinkiMeeting.withZoneSameInstant(
                ZoneId.of("America/New_York")
        );

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm z");

        System.out.println("Helsinki: " + helsinkiMeeting.format(formatter));
        System.out.println("New York: " + newYorkMeeting.format(formatter));

        // Presentation point:
        // LocalDate is a calendar date, Instant is a machine timestamp,
        // ZonedDateTime is for human schedules in a specific region.
        System.out.println();
    }

    private static void doTinyWork() {
        long value = 0;
        for (int i = 0; i < 1_000_000; i++) {
            value += i;
        }
        if (value == -1) {
            System.out.println("Impossible");
        }
    }
}
