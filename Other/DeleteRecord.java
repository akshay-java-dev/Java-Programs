
import java.sql.*;

public class DeleteRecord {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DriverManager.getConnection(
                url, "root", System.getenv("DB_PASSWORD"));
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 1);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record deleted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
