

    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DBConnection {
        private static final String URL = "jdbc:mysql://localhost:3306/pharmacy_db";
        private static final String USER = "root"; // your MySQL username
        private static final String PASSWORD = "password"; // your MySQL password

        public static Connection getConnection() {
            try {
                return DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                System.out.println("Connection Failed!");
                e.printStackTrace();
                return null;
            }
        }
    }

