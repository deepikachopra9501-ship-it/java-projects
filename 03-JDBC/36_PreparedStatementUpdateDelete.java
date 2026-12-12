import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String update = "UPDATE students SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(update)) {
                ps.setDouble(1, 90);
                ps.setInt(2, 3);
                System.out.println("Updated: " + ps.executeUpdate());
            }

            String delete = "DELETE FROM students WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(delete)) {
                ps.setInt(1, 3);
                System.out.println("Deleted: " + ps.executeUpdate());
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
