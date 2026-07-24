package loginpage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/citizen_db";
    private static final String USER = "root";
    private static final String PASSWORD = "citizen";

    public static Connection connect() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

           
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully.");

        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "MySQL JDBC Driver Not Found!\n" + e.getMessage(),
                    "Driver Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Database Connection Failed!\n" + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE);

        }

        return con;
    }
}



