package Supplier;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<String> greeting=()->"Good Morning";
        System.out.println(greeting.get());
    }
    
}
