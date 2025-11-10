import java.util.Optional;

public class optionalOrElseGet {
    public static void main(String[] args) {
        String str=null;

        Optional<String> o1=Optional.ofNullable(str);
        System.out.println(o1.orElseGet(()->"Rehman"));
    }
    
}
