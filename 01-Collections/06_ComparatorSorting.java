import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(1, "Aman", 78));
        list.add(new Student(2, "Riya", 92));
        list.add(new Student(3, "Karan", 85));

        list.sort(Comparator.comparingInt(s -> s.marks));
        System.out.println("Ascending: " + list);

        list.sort(Comparator.comparingInt((Student s) -> s.marks).reversed());
        System.out.println("Descending: " + list);
    }
}
