import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
             Class.forName("com.mysql.cj.jdbc.Driver");

             String url = "jdbc:mysql://localhost:3306/studentdb";
            String user = "root";
            String password = "A@ka8439";

            Connection con = DriverManager.getConnection(url, user, password);

            IO.println("Database Connected Successfully!");
            return con;

        } catch (Exception e) {
            IO.println("Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
