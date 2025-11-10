import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {
    public static void main(String[] args) throws Exception {
        CountDownLatch latch=new CountDownLatch(3);

        Runnable task=()->{
            System.out.println(Thread.currentThread().getName()+"has finished work");
            latch.countDown();


        };

        new Thread(task,"worker-1").start();
        new Thread(task,"worker-2").start();
        new Thread(task,"worker-3").start();

        latch.await();
        System.out.println("All workers finished there works");


    }
    
}
