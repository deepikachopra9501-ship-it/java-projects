public class Main {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            while (true) {
                System.out.println("Background task");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });

        t.setDaemon(true);
        t.start();
        System.out.println("Main thread ends");
    }
}
