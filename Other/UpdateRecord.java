
import java.sql.*;

public class UpdateRecord {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "UPDATE students SET marks = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(
                url, "root", "your_password");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 95);
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record updated successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
