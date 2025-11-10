import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class toMap {
    public static void main(String[] args) {
        List<String> list=Arrays.asList("Syed","Abdul","Rehman","Neha","Kousar");

        Map<String,Integer> list2=list.stream().map(String::toUpperCase).collect(Collectors.toMap(n->n,n->n.length()));

        System.out.println(list2);
    }
    
}
