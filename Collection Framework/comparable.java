import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class comparable {
    public static void main(String[] args) {

        List<student> li=new ArrayList<>();
        li.add(new student(101,"syed","bangalore",78.9));
        li.add(new student(900,"abdul","kolar",80.9));
        li.add(new student(400,"rehman","KGF",99.9));
        li.add(new student(230,"neha","chelur",67.9));
        li.add(new student(298,"kousar","chittoor",87.9));

        Collections.sort(li);

        for(student st:li)
        {
            System.out.println(st);
        }

        // Collections.sort(li, new Comparator<student>() {
        //     @Override
        //     public int compare(student s1,student s2)
        //     {
        //         return s1.marks.compareTo(s2.marks);
        //     }
        // });

        Collections.sort(li, (s1,s2) -> s1.marks.compareTo(s2.marks));

        System.out.println("-------------------------------------------------------");

        for(student stu:li)
        {
            System.out.println(stu);
        }
        
    }
    
}
