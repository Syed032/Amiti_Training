import java.util.function.BiPredicate;

public class CompareStrings {
    public static void main(String[] args) {
        BiPredicate<String,String> isEqual=(a,b)->a.equalsIgnoreCase(b);
        System.out.println(isEqual.test("Hello", "hello"));
        System.out.println(isEqual.test("Hellos", "hello"));
    }
    
}
