public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> System.out.println("Running"));
        System.out.println("Before start: " + t.getState());
        t.start();
        System.out.println("After start: " + t.getState());
        t.join();
        System.out.println("After completion: " + t.getState());
    }
}
