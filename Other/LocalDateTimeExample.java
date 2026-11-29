
import java.time.LocalDateTime;

public class LocalDateTimeExample {
    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now().withNano(0);

        System.out.println("Date and Time: " + now);
        System.out.println("Date: " + now.toLocalDate());
        System.out.println("Time: " + now.toLocalTime());

        System.out.println("After 5 Days: " + now.plusDays(5));
    }
}
