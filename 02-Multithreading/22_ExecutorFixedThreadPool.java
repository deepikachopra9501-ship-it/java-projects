import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            final int task = i;
            pool.execute(() -> System.out.println("Task " + task + " by " + Thread.currentThread().getName()));
        }

        pool.shutdown();
    }
}
