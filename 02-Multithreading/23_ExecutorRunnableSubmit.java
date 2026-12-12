import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(3);

        Runnable task = () -> System.out.println("Runnable executed by " + Thread.currentThread().getName());
        service.submit(task);
        service.submit(task);
        service.submit(task);

        service.shutdown();
    }
}
