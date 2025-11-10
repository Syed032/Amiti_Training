// Create a list of integers {10, 15, 20, 25, 30}
// Use Stream to:
// Filter numbers divisible by 5
// Multiply each by 10
// Collect and print the result

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class task {
    public static void main(String[] args) {
        List<Integer> old=Arrays.asList(10,15,20,25,30);
        System.out.println(old);

        List<Integer> news = old.stream().filter(n->n%5==0).map(n->n*10).collect(Collectors.toList());

        System.out.println(news);
    }
}