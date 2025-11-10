import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class InvokeAll {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<String> task1 = () -> {
            Thread.sleep(1000);
            return "task 1 done by" + Thread.currentThread().getName();
        };

        Callable<String> task2 = () -> {
            Thread.sleep(2000);
            return "task 2 done by" + Thread.currentThread().getName();

        };

        Callable<String> task3 = () -> {
            Thread.sleep(3000);
            return "task 3 done by " + Thread.currentThread().getName();
        };

        List<Callable<String>> tasks = Arrays.asList(task1, task2, task3);

        try {
            List<Future<String>> results = executor.invokeAll(tasks);

            for (Future<String> f : results) {
                System.out.println(f.get());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        executor.shutdown();
    }

}
