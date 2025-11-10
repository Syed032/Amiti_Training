import java.util.Optional;

public class optionalOrElse {
    public static void main(String[] args) {
        String str=null;
        Optional<String> names=Optional.ofNullable(str);
        System.out.println(names.orElse("SyedAbdulRehman"));
    }
}