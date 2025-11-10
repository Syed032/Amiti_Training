// import java.util.ArrayList;
import java.util.Arrays;
// import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;


public class collectionsDemo 
{
    public static void main(String[] args) 
    {
        // Integer[] ar={1,2,3,4,5,6,7,8,9,10,10,10,10};

        // List<Integer> li=Arrays.asList(ar);

        // for(Integer num: new HashSet<>(li))
        // {
        //     int freq=Collections.frequency(li, num);
        //     System.out.println(num+"--->"+freq);
        // }

        String str="Ssyed Abdul Rehman";

        List<String> chars = Arrays.asList(str.toLowerCase().split(""));

        System.out.println(chars);

        for(String st:new HashSet<>(chars))
        {
            int freq=Collections.frequency(chars, st);
            System.out.println(st+"--->"+freq);
        }

    }
}