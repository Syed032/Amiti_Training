import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class InvokeAny {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<String> task1 = () -> {
            Thread.sleep(1000);
            return "task 1 is completed";
        };

        Callable<String> task2 = () -> {
            Thread.sleep(500);
            return "task 2 is completed";

        };

        Callable<String> task3 = () -> {
            Thread.sleep(100);
            return "task 3 is completed";
        };

        List<Callable<String>> tasks = Arrays.asList(task1, task2, task3);

        try {
            String results = executor.invokeAny(tasks);
            System.out.println(results);

        } catch (Exception e) {
            e.printStackTrace();
        }

        executor.shutdown();
    }

}
