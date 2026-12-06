
package in.ioi.pw.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {

	public  boolean insertStudent(String name, int age) {

		String url = System.getenv("DB_URL");
		String username = System.getenv("DB_USER");
		String password = System.getenv("DB_PASSWORD");

		String query = "INSERT INTO students (name, age) VALUES (?, ?)";
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    System.out.println("MYSQL DRIVER LOADED SUCCESSFULLY");

		} catch (ClassNotFoundException e) {

		    System.out.println("MYSQL DRIVER NOT FOUND");
		    e.printStackTrace();
		}


		try (Connection con = DriverManager.getConnection(url, username, password);

				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, name);
			ps.setInt(2, age);

			int result = ps.executeUpdate();

			return result > 0;

		} catch (SQLException e) {

			e.printStackTrace();
			return false;
		}
	}
}
