
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class date_time {
    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter date =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        DateTimeFormatter month =
            DateTimeFormatter.ofPattern("MMMM");

        DateTimeFormatter time12 =
            DateTimeFormatter.ofPattern("hh:mm:ss a");

        DateTimeFormatter time24 =
            DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("Current Date: " + now.format(date));

        System.out.println("Month Name: " + now.format(month));

        System.out.println("12 Hour Format: " + now.format(time12));

        System.out.println("24 Hour Format: " + now.format(time24));
    }
}

