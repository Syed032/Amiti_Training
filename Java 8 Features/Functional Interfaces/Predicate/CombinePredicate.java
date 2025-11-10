import java.util.function.BiPredicate;

public class CombinePredicate {
    public static void main(String[] args) {
        
        BiPredicate<String,String> empty=(a,b)->!a.isEmpty() && !b.isEmpty();
        BiPredicate<String,String> equal=(a,b)->a.equalsIgnoreCase(b);

        BiPredicate<String,String> valid=empty.and(equal);

        System.out.println(valid.test("hello", "Hello"));
        System.out.println(valid.test("syed", "syed"));
        System.out.println(valid.test("hello", ""));
    }
    
}
