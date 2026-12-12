class Shared {
    synchronized void waitForSignal() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " waiting");
        wait();
        System.out.println(Thread.currentThread().getName() + " resumed");
    }

    synchronized void releaseAll() {
        System.out.println("Releasing all waiting threads");
        notifyAll();
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Shared shared = new Shared();

        Thread a = new Thread(() -> waitSafely(shared), "Thread-A");
        Thread b = new Thread(() -> waitSafely(shared), "Thread-B");
        a.start();
        b.start();

        Thread.sleep(500);
        shared.releaseAll();
    }

    static void waitSafely(Shared shared) {
        try {
            shared.waitForSignal();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
