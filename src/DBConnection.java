import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Port 3306 and database financeDB as seen in your screenshot
    private static final String URL = "jdbc:mysql://localhost:3306/financedb";
    private static final String USER = "root";
    // USE THE EXACT PASSWORD YOU JUST TYPED INTO WORKBENCH
    private static final String PASSWORD = "Sam@123"; 

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver not found", e);
        }
    }
}