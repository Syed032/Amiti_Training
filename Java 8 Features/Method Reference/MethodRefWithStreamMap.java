import java.util.Arrays;
import java.util.List;

public class MethodRefWithStreamMap {
    public static void main(String[] args) {
        
        List<String> names=Arrays.asList("syed","abdul","rehman");

        names.stream().map(String::toUpperCase).forEach(System.out::println);

        names.stream().map(n->n.toUpperCase()).forEach(System.out::println);
    }
    
}
