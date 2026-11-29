
import java.time.LocalTime;

public class LocalTimeExample {
    public static void main(String[] args) {

        LocalTime time = LocalTime.now().withNano(0);

        System.out.println("Current Time: " + time);
        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());

        System.out.println("After 2 Hours: " + time.plusHours(2));
    }
}
