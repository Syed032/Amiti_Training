import java.util.Optional;

public class AvoidNPE {
    public static void main(String[] args) {
        User u=new User("syed@gmail.com");

        Optional<String> email=Optional.ofNullable(u.getEmail());
        System.out.println(email.orElse("No email Found"));

        
    }
    
}
