import java.util.concurrent.Semaphore;

public class SemaphoreDemo {
    public static void main(String[] args) {
        Semaphore semaphore =new Semaphore(2);

        Runnable task=()->{
            try{

                semaphore.acquire();
                System.out.println(Thread.currentThread().getName());
                Thread.sleep(5000);   
            }catch(Exception e){
                e.printStackTrace();
            }finally{
                System.out.println(Thread.currentThread().getName()+"released");
                semaphore.release();
            }
        };

        for(int i=0; i<=5; i++)
        {
            new Thread(task,"Thread-"+i).start();
        }


    }

}
