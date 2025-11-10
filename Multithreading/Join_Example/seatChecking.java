package Join_Example;

public class seatChecking extends Thread {
    public void run()
    {
        System.out.println("seat checking has started..");

        try{
            Thread.sleep(5000);
        }catch(Exception e)
        {
            e.printStackTrace();
        }

        System.out.println("seat cheacking has finished");
    }

    
}