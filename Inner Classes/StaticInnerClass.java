public class StaticInnerClass {
    static String message = "i am from static outer class";

    public static class InnerClass 
    {
        public void display() 
        {
            System.out.println(message);
        }
    }

    public static void main(String[] args) {
        StaticInnerClass.InnerClass sic=new StaticInnerClass.InnerClass();
        sic.display();
        
    }

}
