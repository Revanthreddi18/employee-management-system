import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    public static Connection connect() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/ems_db";
        String user = "root";
        String pass = System.getenv("Revanth581@") != null 
                ? System.getenv("Revanth581@") 
                : "Revanth581@";
        return DriverManager.getConnection(url, user, pass);
    }
}