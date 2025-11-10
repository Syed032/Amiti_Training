package Function;

import java.util.function.BiFunction;

public class Combine2String {
    public static void main(String[] args) {
        BiFunction<String,String,String> combine=(st1,st2)->st1+" "+st2;
        System.out.println(combine.apply("Syed", "Rehman"));
    }
    
}
