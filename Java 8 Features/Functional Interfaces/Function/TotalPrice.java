package Function;

import java.util.function.BiFunction;

public class TotalPrice {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> totalprice=(price,quatity)->price * quatity;
        System.out.println(totalprice.apply(20, 5));
    }
    
}
