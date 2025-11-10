import java.util.Arrays;
import java.util.List;

public class FilterMapCollect {
    public static void main(String[] args) {
        List<String> oldli=Arrays.asList("syed","abdul","rehman");

        oldli.stream().filter(s->s.length()>4).map(s->s.toUpperCase()).forEach(System.out::println);
    }
    
}
