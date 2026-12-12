import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ExecutorService service = Executors.newFixedThreadPool(2);

        Future<Integer> first = service.submit(() -> 100);
        Future<Integer> second = service.submit(() -> 200);

        System.out.println("First: " + first.get());
        System.out.println("Second: " + second.get());

        service.shutdown();
    }
}
