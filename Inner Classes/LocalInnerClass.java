public class LocalInnerClass {
    void display()
    {
        class LocalInner
        {
            void msg()
            {
                System.out.println("Hello i am from local inner class");
            }
        }
        LocalInner li=new LocalInner();
        li.msg();
    }
    public static void main(String[] args) {
        LocalInnerClass lic=new LocalInnerClass();
        lic.display();
        
    }
    
}
