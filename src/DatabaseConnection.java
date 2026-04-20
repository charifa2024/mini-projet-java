import java.sql.*;

public class DatabaseConnection {
    private static final String URL  = "jdbc:mysql://localhost:3306/gestion_paie";
    private static final String USER = "root";
    private static final String PASS = "";

    private static Connection instance;

    private DatabaseConnection() {}

    public static Connection getInstance() throws SQLException {
        if (instance == null || instance.isClosed()) {
            instance = DriverManager.getConnection(URL, USER, PASS);
        }
        return instance;
    }
}
