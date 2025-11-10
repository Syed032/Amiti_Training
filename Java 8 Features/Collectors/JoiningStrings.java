import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoiningStrings {
    public static void main(String[] args) {
        List<String> words=Arrays.asList("Hello","everyone","my","name","is","Syed");

        String sentence=words.stream().collect(Collectors.joining(" "));

        System.out.println(sentence);
    }
    
}
