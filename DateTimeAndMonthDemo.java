import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class DateTimeAndMonthDemo {

    public static void main(String[] args) {

        // 1. Create LocalDateTime object and format it
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String formattedDate = now.format(formatter);
        System.out.println("Formatted Date and Time: " + formattedDate);

        System.out.println("\nMonths and number of days (Non-Leap Year):");

        // 2. Print all months and number of days (non-leap year)
        for (Month month : Month.values()) {
            System.out.println(month + " : " + month.length(false) + " days");
        }
    }
}
