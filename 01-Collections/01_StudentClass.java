import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student(1, "Aman", 88.5);
        s.display();
    }
}
