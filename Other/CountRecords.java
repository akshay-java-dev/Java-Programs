
import java.sql.*;

public class CountRecords {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "SELECT COUNT(*) FROM students";

        try (Connection con = DriverManager.getConnection(
                url, "root", System.getenv("DB_PASSWORD"));
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("Total Students: " + rs.getInt(1));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
