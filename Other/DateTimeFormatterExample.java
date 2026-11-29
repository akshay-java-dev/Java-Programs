
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeFormatterExample {
    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                    "dd-MM-yyyy hh:mm:ss a", Locale.ENGLISH
                );

        String formattedDate = now.format(formatter);

        System.out.println("Formatted Date: " + formattedDate);
    }
}
