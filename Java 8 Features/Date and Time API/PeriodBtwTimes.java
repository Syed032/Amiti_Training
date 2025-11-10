import java.time.Duration;
import java.time.LocalTime;

public class PeriodBtwTimes {
    public static void main(String[] args) {
        LocalTime start=LocalTime.of(5,20,10);
        LocalTime end=LocalTime.of(7,20,10);
        Duration d=Duration.between(start, end);

        System.out.println(d.toHours());
        System.out.println(d.toMinutes());
        System.out.println(d.toSeconds());
    }
    
}
