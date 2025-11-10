import java.util.Optional;

public class optionalOfNullable {
    public static void main(String[] args) {
        String s1=null;
        String s2="Syed";
        String s3="";
        String s4;

        Optional<String> o1=Optional.ofNullable(s1);
        Optional<String> o2=Optional.ofNullable(s2);
        Optional<String> o3=Optional.ofNullable(s3);
        // Optional<String> o4=Optional.ofNullable(s4);

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
    }
    
}
