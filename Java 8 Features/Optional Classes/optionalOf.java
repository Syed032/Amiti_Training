import java.util.Optional;

public class optionalOf {
    public static void main(String[] args) {
        Optional<String> name=Optional.of("Syed");
        System.out.println(name);

        String str="";
        Optional<String> names =Optional.ofNullable(str);
        System.out.println(names);

    }
}