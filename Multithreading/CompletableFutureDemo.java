import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    public static void main(String[] args) throws Exception {
        CompletableFuture<Integer> future=CompletableFuture.supplyAsync(()->{
            System.out.println("calculating....");
            return 10+5;
        });

        CompletableFuture<Integer> result=future.thenApply(sum->sum*2);

        System.out.println("Result : "+result.get());
    }
    
}
