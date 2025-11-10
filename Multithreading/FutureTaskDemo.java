import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class FutureTaskDemo {
    public static void main(String[] args) {
        Callable<Integer> callable=()->{
            int sum=0;
            for(int i=1; i<=5; i++)
            {
                sum=sum+i;
            }

            return sum;
        };

        FutureTask<Integer> futureTask=new FutureTask<>(callable);

        Thread t=new Thread(futureTask);
        t.start();

        try{
            System.out.println(futureTask.get());
        }catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
}
