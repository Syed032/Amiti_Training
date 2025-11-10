import java.util.stream.IntStream;

public class StreamFromArray {
    public static void main(String[] args) {
        int[] ar = { 1, 2, 3, 4, 5 };

        int sum = IntStream.of(ar).sum();

        System.out.println(sum);
    }

}
