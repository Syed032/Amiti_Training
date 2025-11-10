import java.util.function.Supplier;

public class ConstructorRef {
    public static void main(String[] args) {
        Supplier<Student> s=Student::new;
        Supplier<Student> s2=()->new Student();

        System.out.println(s);
        System.out.println(s2);

        s.get();
    }
    
}
