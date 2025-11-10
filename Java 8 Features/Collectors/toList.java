import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class toList {
    public static void main(String[] args) {
        List<String> list=Arrays.asList("Syed","Abdul","Rehman","Neha","Kousar");
        
        List<String> FinalList=list.stream().map(String::toUpperCase).collect(Collectors.toList());

        System.out.println(FinalList);
        System.out.println(list);
        
    }
}