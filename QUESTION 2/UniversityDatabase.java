import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UniversityDatabase {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/university_db";
        String user = "admin";
        String password = "secure123";

        try (Connection connection =
                DriverManager.getConnection(url, user, password)) {

            System.out.println("Connected successfully.");

            String createTable =
                "CREATE TABLE IF NOT EXISTS courses ("
                + "course_id INT PRIMARY KEY, "
                + "course_name VARCHAR(100), "
                + "credits INT, "
                + "department VARCHAR(50))";

            Statement statement = connection.createStatement();
            statement.executeUpdate(createTable);

            String insert =
                "INSERT INTO courses VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                connection.prepareStatement(insert);

            ps.setInt(1, 101);
            ps.setString(2, "Advanced Programming");
            ps.setInt(3, 3);
            ps.setString(4, "Computer Science");
            ps.executeUpdate();

            ps.setInt(1, 102);
            ps.setString(2, "Database Systems");
            ps.setInt(3, 3);
            ps.setString(4, "Computer Science");
            ps.executeUpdate();

            ps.setInt(1, 103);
            ps.setString(2, "Computer Networks");
            ps.setInt(3, 4);
            ps.setString(4, "Information Technology");
            ps.executeUpdate();

            String select =
                "SELECT * FROM courses WHERE department = ?";

            PreparedStatement query =
                connection.prepareStatement(select);

            query.setString(1, "Computer Science");

            ResultSet rs = query.executeQuery();

            System.out.println("\nComputer Science Courses:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("course_id") + " - "
                    + rs.getString("course_name")
                    + " - Credits: "
                    + rs.getInt("credits")
                );
            }

        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
