package Join_Example;

public class join {
    public static void main(String[] args) throws InterruptedException {
        seatCleaning s1=new seatCleaning();
        seatChecking c1=new seatChecking();

        s1.join();
        c1.join();

        s1.start();
        c1.start();
        
        System.out.println("Now threater is ready for movie");
    }
    
}
