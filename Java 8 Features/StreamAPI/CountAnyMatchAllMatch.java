import java.util.Arrays;
import java.util.List;

public class CountAnyMatchAllMatch {
    public static void main(String[] args) {
        List<Integer> oldli=Arrays.asList(2,4,6);

        Long above=oldli.stream().filter(n->n>15).count();
        boolean allEven=oldli.stream().allMatch(n->n%2==0);
        boolean anyAbove=oldli.stream().anyMatch(n->n>2);

        System.out.println(above);
        System.out.println(allEven);
        System.out.println(anyAbove);

        
    }
    
}
