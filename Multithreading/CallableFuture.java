import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFuture {
    public static void main(String[] args) {
        
        ExecutorService executor=Executors.newFixedThreadPool(2);

        Callable<Integer> task=()->{
            int sum=0;
            for(int i=0; i<=5; i++)
            {
                sum=sum+i;
                Thread.sleep(2000);
            }
            return sum;
        };

        Future<Integer> result=executor.submit(task);
        System.out.println("task submitted");

        try{
            Integer value=result.get();
            System.out.println("the total sum amount is "+value);
        }catch(Exception e)
        {
            e.printStackTrace();
        }

        executor.shutdown();
    }
    
}
