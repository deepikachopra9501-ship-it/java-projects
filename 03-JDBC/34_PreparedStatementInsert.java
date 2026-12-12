import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        String sql = "INSERT INTO students(id, name, marks) VALUES (?, ?, ?)";
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, 3);
            ps.setString(2, "Karan");
            ps.setDouble(3, 84.5);
            System.out.println(ps.executeUpdate() + " row inserted");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
