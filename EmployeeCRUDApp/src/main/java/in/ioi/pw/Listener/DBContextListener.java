package in.ioi.pw.Listener;

import java.sql.Connection;
import java.sql.SQLException;

import in.ioi.pw.Util.DBUtil;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DBContextListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		Connection con = DBUtil.getConnection();
		ServletContext context = sce.getServletContext();
		context.setAttribute("dbConnection", con);
		System.out.println("Database connection initialized and stored in ServletContext.");
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		ServletContext context = sce.getServletContext();
		Connection con = (Connection) context.getAttribute("dbConnection");
		if (con != null) {
			try {
				if (!con.isClosed()) {
					con.close();
				}
				System.out.println("Database connection closed.");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
