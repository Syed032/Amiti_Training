import java.util.Optional;

public class optionalIfPresent {
    public static void main(String[] args) {
        String str="Syed";
        Optional<String> o1=Optional.ofNullable(str);
        o1.ifPresent(n->System.out.println("Hello "+n));
    }
    
}
