import java.util.Arrays;
import java.util.List;

public class PrintEven {
    public static void main(String[] args) {
        List<Integer> lt=Arrays.asList(10,15,20,25,30);
        lt.stream().filter(n->n%2==0).forEach(System.out::println);
    }
}


//filter and print 
