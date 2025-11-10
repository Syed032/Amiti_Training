package StaticMethods;

public class MainMath {
    public static void main(String[] args) {
        int result=Maths.add(10, 20);
        System.out.println(result);

        //You cannot call a static method using an object of the class that implements the interface.
    }
    
}
