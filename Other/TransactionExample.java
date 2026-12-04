
import java.sql.*;

public class TransactionExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_practice";
        String sql = "INSERT INTO students(name, marks) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(
                url, "root", System.getenv("DB_PASSWORD"))) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "Amit");
                ps.setInt(2, 85);
                ps.executeUpdate();

                ps.setString(1, "Rohan");
                ps.setInt(2, 90);
                ps.executeUpdate();

                con.commit();

                System.out.println("Transaction successful!");

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Transaction failed!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
