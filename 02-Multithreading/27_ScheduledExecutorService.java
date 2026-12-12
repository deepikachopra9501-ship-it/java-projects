import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        scheduler.scheduleAtFixedRate(
            () -> System.out.println("Scheduled task: " + System.currentTimeMillis()),
            0, 2, TimeUnit.SECONDS
        );

        Thread.sleep(6500);
        scheduler.shutdown();
    }
}
