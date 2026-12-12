import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Database connected successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
