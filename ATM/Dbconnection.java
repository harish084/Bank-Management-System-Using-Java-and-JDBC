package ATM;
import java.sql.*;

public class Dbconnection {
    public Connection getconnection() throws SQLException{
        String url="jdbc:mysql://localhost:3306/bankmanagement";
        String uname="root";
        String password="Harish@48";
        return DriverManager.getConnection(url,uname,password);
    }
}
