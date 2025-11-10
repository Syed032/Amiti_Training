import java.time.LocalDate;
import java.time.Period;

public class PeriodBtwDates {
    public static void main(String[] args) {
        LocalDate date1=LocalDate.of(2003, 8, 24);
        LocalDate date2=LocalDate.now();

        Period p=Period.between(date1, date2);

        System.out.println("Age difference is "+p.getYears()+" years "+p.getMonths()+" months "+p.getDays()+" days");
    }
    
}
