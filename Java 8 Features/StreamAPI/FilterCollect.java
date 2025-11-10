import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;

public class FilterCollect {
    public static void main(String[] args) {
        List<Integer> oldli=Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Integer> newli=oldli.stream().filter(n->n%2==0).collect(Collectors.toList());

        System.out.println(newli);


    }
    
}
