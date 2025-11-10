import java.util.function.BiPredicate;

public class UsernamePassword {
    public static void main(String[] args) {
        BiPredicate<String,String> login=(user,pass)->user.equals("admin") && pass.equals("1234");
        System.out.println(login.test("syed", "1234"));
        System.out.println(login.test("admin", "1234"));
    }
    
}
