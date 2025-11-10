import java.util.Arrays;
import java.util.List;

public class SortedLimitDistinct {
    public static void main(String[] args) {
        List<Integer> oldli=Arrays.asList(5, 2, 8, 1, 2, 8, 10);

        oldli.stream().sorted().distinct().limit(3).forEach(System.out::println);
    }
    
}
