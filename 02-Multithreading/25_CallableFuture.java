import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ExecutorService service = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> 10 + 20;
        Future<Integer> result = service.submit(task);

        System.out.println("Result: " + result.get());
        service.shutdown();
    }
}
