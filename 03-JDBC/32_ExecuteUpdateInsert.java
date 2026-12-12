import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        String sql = "INSERT INTO students(id, name, marks) VALUES (2, 'Riya', 91)";
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {
            int rows = st.executeUpdate(sql);
            System.out.println(rows + " row inserted");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
