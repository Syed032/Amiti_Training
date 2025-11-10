import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountingElements {
    public static void main(String[] args) {
        long count=Stream.of("a","b","c","d","e","f").collect(Collectors.counting());
        System.out.println(count);
    }
    
}
