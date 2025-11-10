import java.time.LocalDate;

public class CustomDate {
    public static void main(String[] args) {
        LocalDate date=LocalDate.of(2024, 8, 24);
        System.out.println(date);

        System.out.println(date.getYear());
        System.out.println(date.getMonth());
        System.out.println(date.getDayOfWeek());
        
    }
    
}
