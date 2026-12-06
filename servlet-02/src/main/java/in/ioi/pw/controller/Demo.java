
package in.ioi.pw.controller;

import java.io.IOException;

import in.ioi.pw.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/first", loadOnStartup = 1)

public class Demo extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final StudentDAO dao = new StudentDAO();

	static {
		System.out.println("first");
	}


@Override
protected void doPost(
    HttpServletRequest request,
    HttpServletResponse response
) throws ServletException, IOException {

    System.out.println("post method executing");

    request.setCharacterEncoding("UTF-8");

    String name = request.getParameter("inp1");
    String ageValue = request.getParameter("inp2");

    try {

        if (name == null || name.isBlank() ||
            ageValue == null || ageValue.isBlank()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Name and age are required"
            );
            return;
        }

        int age = Integer.parseInt(ageValue);

        if (age <= 0) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Age must be positive"
            );
            return;
        }

        boolean inserted = dao.insertStudent(name, age);

        if (inserted) {

            System.out.println("Record inserted successfully");

            response.sendRedirect(
                request.getContextPath() + "/response"
            );

        } else {

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Database insertion failed"
            );
        }

    } catch (NumberFormatException e) {

        response.sendError(
            HttpServletResponse.SC_BAD_REQUEST,
            "Age must be a valid number"
        );
    }
}

}
