import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {

        String insert = "INSERT INTO students(id, name, marks) VALUES (1, 'Aman', 88.5)";
        String select = "SELECT * FROM students";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {
            st.executeUpdate(insert);
            try (ResultSet rs = st.executeQuery(select)) {
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " " +
                        rs.getString("name") + " " + rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
