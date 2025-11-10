import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SumAvg {
    public static void main(String[] args) {
        
        List<Integer> marks=Arrays.asList(70, 80, 90);

        int sum=marks.stream().collect(Collectors.summingInt(i->i));
        double avg=marks.stream().collect(Collectors.averagingDouble(i->i));

        System.out.println("Total sum is "+sum);
        System.out.println("Total average is "+avg);
    }
    
}
