
import java.sql.*;

public class SearchRecord {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "SELECT * FROM students WHERE name = ?";

        try (Connection con = DriverManager.getConnection(
                url, "root", System.getenv("DB_PASSWORD"));
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Rahul");

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Marks: " + rs.getInt("marks"));
                } else {
                    System.out.println("Student not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
