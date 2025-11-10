import java.util.Arrays;
import java.util.List;

public class MapUpperCase {
    public static void main(String[] args) {
        List<String> oldli=Arrays.asList("syed","abdul","rehman");
        oldli.stream().map(n->n.toUpperCase()).forEach(System.out::println);
    }
}
