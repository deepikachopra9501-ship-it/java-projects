class Message {
    synchronized void waitForMessage() throws InterruptedException {
        System.out.println("Waiting...");
        wait();
        System.out.println("Notification received");
    }

    synchronized void sendMessage() {
        System.out.println("Sending notification");
        notify();
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Message message = new Message();
        Thread waiter = new Thread(() -> {
            try {
                message.waitForMessage();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        waiter.start();
        Thread.sleep(500);
        message.sendMessage();
    }
}
