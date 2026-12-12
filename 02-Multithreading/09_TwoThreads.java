class Task extends Thread {
    String taskName;

    Task(String taskName) {
        this.taskName = taskName;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " : " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        new Task("Task A").start();
        new Task("Task B").start();
    }
}
