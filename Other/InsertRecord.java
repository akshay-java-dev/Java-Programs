
import java.sql.*;

public class InsertRecord {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "INSERT INTO students(name, marks) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(
                url, "root", "your_password");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Rahul");
            ps.setInt(2, 85);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
