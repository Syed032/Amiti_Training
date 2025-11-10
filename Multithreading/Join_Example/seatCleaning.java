package Join_Example;

public class seatCleaning extends Thread {
    public void run()
    {
        System.out.println("seat cleaning has started..");

        try{
            Thread.sleep(5000);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("seat cleaning has finished..");
    }

    
}
