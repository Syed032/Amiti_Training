package deadlock;

public class Task extends Thread {

    private Resources r1;
    private Resources r2;

    Task(Resources r1,Resources r2)
    {
        this.r1=r1;
        this.r2=r2;
    }

    public void run()
    {
        synchronized (r1)
        {
            System.out.println(Thread.currentThread().getName()+"locked "+r1.name);
            try{
                Thread.sleep(100);
            }catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        synchronized (r2)
        {
            System.out.println(Thread.currentThread().getName()+"locked "+r2.name);
            try{
                Thread.sleep(100);
            }catch(Exception e)
            {
                e.printStackTrace();
            }
        }
    }
    
}
