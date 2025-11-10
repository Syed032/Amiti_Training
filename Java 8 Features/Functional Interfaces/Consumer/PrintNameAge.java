package Consumer;

import java.util.function.BiConsumer;

public class PrintNameAge {
    public static void main(String[] args) {
        BiConsumer<String,Integer> details=(name,age)->System.out.println("I am "+name+"and my age is "+age);
        details.accept("SyedRehman", 22);
        
    }
    
}
