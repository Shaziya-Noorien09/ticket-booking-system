package ticket.booking.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    // Database connection details
    private static final String URL =
            "jdbc:mysql://localhost:3306/ticket_booking";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "123_shaziya";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

        } catch (SQLException | ClassNotFoundException e) {

            throw new RuntimeException(
                    "Database connection failed", e);
        }
    }
}
