public class ThreadClass extends Thread {


    public void run()
    {
        System.out.println("my thread 1 started ");
        
        try {
            Thread.sleep(5000);
            System.out.println(Thread.currentThread().getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        




    }

    public static void main(String[] args) {
        ThreadClass t1=new ThreadClass();
        t1.start();
        t1.setName("Thread-1");
    }

    
}