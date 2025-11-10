public class NonstaticInnerClass {
    String message="Hello i am from outer class";

    class InnerClass{
        public void display()
        {
            System.out.println(message);
        }
    }
    public static void main(String[] args) {
        NonstaticInnerClass ns=new NonstaticInnerClass();
        NonstaticInnerClass.InnerClass ic= ns.new InnerClass();
        ic.display();
        
    }
    
}