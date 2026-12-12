import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 4; i++) {
            final int number = i;
            service.submit(() -> {
                System.out.println("Task " + number);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        service.shutdown();
        if (service.awaitTermination(5, TimeUnit.SECONDS)) {
            System.out.println("All tasks completed");
        } else {
            System.out.println("Timeout");
        }
    }
}
