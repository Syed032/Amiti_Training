package Consumer;

import java.util.HashMap;
import java.util.Map;

public class MapBiConsumer {
    public static void main(String[] args) {
        Map<String,Integer> hm=new HashMap<>();
        hm.put("English", 99);
        hm.put("Economics", 40);
        hm.put("Social", 98);
        hm.put("Hindi", 29);
        hm.put("Science", 100);

        hm.forEach((subject,score)->System.out.println(subject+"--->"+score));
    }
    
}
