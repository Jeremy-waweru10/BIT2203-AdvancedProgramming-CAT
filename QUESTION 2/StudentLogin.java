import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentLogin {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/university_db";
        String username = "admin";
        String password = "secure123";

        String registrationNumber = "BIT/001/2026";
        String studentPassword = "student123";

        String sql = "SELECT registration_number FROM students "
                   + "WHERE registration_number = ? AND password = ?";

        try (
            Connection connection =
                DriverManager.getConnection(url, username, password);

            PreparedStatement statement =
                connection.prepareStatement(sql)
        ) {

            statement.setString(1, registrationNumber);
            statement.setString(2, studentPassword);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                System.out.println("Login successful.");
            } else {
                System.out.println(
                    "Invalid registration number or password."
                );
            }

        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
