package in.ioi.pw;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FirstServlet
 */
@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FirstServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // 1. Set the response type
        response.setContentType("text/html");

        // 2. Get the PrintWriter
        PrintWriter pw = response.getWriter();

        // 3. Receive form data
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");

        // 4. Receive multiple checkbox values
        String[] courses = request.getParameterValues("course");

        // 5. Convert the course array into a single String
        String courseList = "";

        if (courses != null) {
            for (String c : courses) {
                courseList += c + ", ";
            }

            // Remove the extra comma and space at the end
            courseList = courseList.substring(0, courseList.length() - 2);
        } else {
            courseList = "No course selected";
        }

        // 6. Generate HTML response
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>Student Information</title>");

        pw.println("<style>");
        pw.println("body { font-family: Arial; text-align: center; }");
        pw.println("table { border-collapse: collapse; margin: 20px auto; }");
        pw.println("th, td { border: 1px solid black; padding: 12px; }");
        pw.println("th { background-color: lightblue; }");
        pw.println("</style>");

        pw.println("</head>");
        pw.println("<body>");

        pw.println("<table>");

        pw.println("<caption><h2>Student Information</h2></caption>");

        // Column headings
        pw.println("<tr>");
        pw.println("<th>Name</th>");
        pw.println("<th>Phone</th>");
        pw.println("<th>Course</th>");
        pw.println("</tr>");

        // Student data
        pw.println("<tr>");
        pw.println("<td>" + name + "</td>");
        pw.println("<td>" + phone + "</td>");
        pw.println("<td>" + courseList + "</td>");
        pw.println("</tr>");

        pw.println("</table>");

        pw.println("</body>");
        pw.println("</html>");
    }

}
