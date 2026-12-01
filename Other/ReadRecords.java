
import java.sql.*;

public class ReadRecords {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "SELECT * FROM students";

        try (Connection con = DriverManager.getConnection(
                url, "root", "your_password");
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Marks: " + rs.getInt("marks"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
