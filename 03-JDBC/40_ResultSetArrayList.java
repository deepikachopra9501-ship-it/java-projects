import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/college";

        try (Connection con = DriverManager.getConnection(url, "root", "YOUR_PASSWORD");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("marks")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }
}

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}
