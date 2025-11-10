import java.util.function.BiPredicate;

public class BiPredicateDemo {
    public static void main(String[] args) {
        BiPredicate<Integer,Integer> sumEven=(a,b)->(a+b)%2==0;
        System.out.println(sumEven.test(2, 2));
    }
    
}
