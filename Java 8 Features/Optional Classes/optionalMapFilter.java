import java.util.Optional;

public class optionalMapFilter {
    public static void main(String[] args) {
        String str="syed";

        Optional<String> o1=Optional.of(str);
        o1.map(String::toUpperCase).filter(n->n.startsWith("S")).ifPresent(System.out::println);
    }
    
}
