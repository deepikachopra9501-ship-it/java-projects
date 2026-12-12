import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {
            int updated = st.executeUpdate("UPDATE students SET marks = 95 WHERE id = 1");
            System.out.println("Updated rows: " + updated);

            int deleted = st.executeUpdate("DELETE FROM students WHERE id = 2");
            System.out.println("Deleted rows: " + deleted);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
