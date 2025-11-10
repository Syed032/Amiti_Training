import java.util.Arrays;
import java.util.List;

public class MethodRefWithCustomMethod {
    public static void main(String[] args) {
        List<String> names=Arrays.asList("Syed","Abdul","Rehman");

        names.forEach(MethodRefWithCustomMethod::printName);
    }

    public static void printName(String name)
    {
        System.out.println("Hello "+name);
    }
}