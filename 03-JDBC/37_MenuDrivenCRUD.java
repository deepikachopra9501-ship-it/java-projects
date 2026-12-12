import java.sql.*;
import java.util.Scanner;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            while (true) {
                System.out.println("\\n1.Insert  2.View  3.Update  4.Delete  5.Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("ID, name, marks: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    double marks = sc.nextDouble();
                    try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO students VALUES (?, ?, ?)")) {
                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setDouble(3, marks);
                        ps.executeUpdate();
                        System.out.println("Inserted");
                    }
                } else if (choice == 2) {
                    try (Statement st = con.createStatement();
                         ResultSet rs = st.executeQuery("SELECT * FROM students")) {
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3));
                        }
                    }
                } else if (choice == 3) {
                    System.out.print("Enter ID and new marks: ");
                    int id = sc.nextInt();
                    double marks = sc.nextDouble();
                    try (PreparedStatement ps = con.prepareStatement(
                            "UPDATE students SET marks=? WHERE id=?")) {
                        ps.setDouble(1, marks);
                        ps.setInt(2, id);
                        System.out.println("Updated rows: " + ps.executeUpdate());
                    }
                } else if (choice == 4) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    try (PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM students WHERE id=?")) {
                        ps.setInt(1, id);
                        System.out.println("Deleted rows: " + ps.executeUpdate());
                    }
                } else if (choice == 5) {
                    break;
                } else {
                    System.out.println("Invalid choice");
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
