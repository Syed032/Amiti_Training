public class Anonymous{
    public static void main(String[] args) {
        Animal dog=new Animal() {
            public void sound()
            {
                System.out.println("barks");
            }
        };

        dog.sound();
    }
    
}
