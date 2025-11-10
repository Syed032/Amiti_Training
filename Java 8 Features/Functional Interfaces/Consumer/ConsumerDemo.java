package Consumer;

import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        
        Consumer<String> display=(a)->System.out.println("Hello "+a);
        display.accept("World...");
    }
    
}
