class Worker extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Worker: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Worker t = new Worker();
        t.start();
        t.join();
        System.out.println("Main continues after worker finishes");
    }
}
