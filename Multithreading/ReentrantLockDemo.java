import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    private final ReentrantLock lock = new ReentrantLock();
    private int count = 0;

    public void increment()
    {
        lock.lock();
        try{
            count++;
            System.out.println(Thread.currentThread().getName()+"---->"+count);
        }finally{
            lock.unlock();
        }
    }

    
    public static void main(String[] args) {
        ReentrantLockDemo r=new ReentrantLockDemo();

        Runnable task =()->{
            for(int i=0; i<3; i++)
            {
                r.increment();
            }

        };

        Thread t1=new Thread(task,"Thread-A");
        Thread t2=new Thread(task,"Thread-B");

        t1.start();
        t2.start();
        
    }
}
