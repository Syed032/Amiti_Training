import java.time.LocalDate;

public class AddSubDates {
    public static void main(String[] args) {
        LocalDate date=LocalDate.now();

        LocalDate nextWeek=date.plusWeeks(1);
        LocalDate prevMonth=date.minusMonths(1);

        System.out.println(date);
        System.out.println(nextWeek);
        System.out.println(prevMonth);
    }
    
}
