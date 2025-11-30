
package hotelMgmtTuto;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection connect() {
        Connection con = null;
        try {

            String url = "jdbc:mysql://localhost:3307/hotelMgmtTuto";
            String user = "root";
            String password = "";


            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            System.out.println(" Kết nối MySQL thành công!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(" Kết nối thất bại: " + e.getMessage());
        }
        return con;
    }
}
 class TestConnection {
    public static void main(String[] args) {
        DBConnection.connect();
    }
}
