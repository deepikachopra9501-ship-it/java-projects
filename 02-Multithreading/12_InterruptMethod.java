class Worker extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Working " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Worker was interrupted");
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Worker t = new Worker();
        t.start();
        Thread.sleep(1500);
        t.interrupt();
    }
}
