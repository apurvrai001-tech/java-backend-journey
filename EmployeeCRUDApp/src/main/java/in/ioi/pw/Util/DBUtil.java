
package in.ioi.pw.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	static Connection connection;
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try{
        	if(connection==null || connection.isClosed()) {
				connection = DriverManager.getConnection(url, username, password);
			}
        }catch(SQLException e) {
        	e.printStackTrace();
        }
        return connection;
    }
}
