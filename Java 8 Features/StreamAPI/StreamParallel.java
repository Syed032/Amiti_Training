import java.util.Arrays;
import java.util.List;

public class StreamParallel {
    public static void main(String[] args) {
        List<Integer> oldli=Arrays.asList(1,2,3,4,5,6,7,8,9);


        oldli.stream().forEach(System.out::print);
        System.out.println();
        oldli.parallelStream().forEach(System.out::print);
    }
    
}
