import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class toSet {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(1,1,2,2,3,3,4,4,5,5,6,7);
        System.out.println(list);
        Set<Integer> set=list.stream().collect(Collectors.toSet());
        System.out.println(set);
    }
    
}
