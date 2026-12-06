package in.ioi.pw.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MySecondServlet
 */
@WebServlet(urlPatterns = "/response",loadOnStartup=2)
public class MySecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MySecondServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    static {
    	System.out.println("Second");
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("get method executing");
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter write =response.getWriter();
		String username = request.getParameter("inp1");
		String age = request.getParameter("inp2");
		write.println("<html><head><title>SERVER Response</title></head>");
		write.println("<body>");
		write.println("<marquee>" + escapeHtmlText(username) + " " + escapeHtmlText(age) + "</marquee>");
		write.println("</body>");
		write.println("</html>");
		write.close();
	}

	private static String escapeHtmlText(String value) {
		String input = String.valueOf(value);
		StringBuilder escaped = new StringBuilder(input.length());
		for (int i = 0; i < input.length(); i++) {
			switch (input.charAt(i)) {
				case '&': escaped.append("&amp;"); break;
				case '<': escaped.append("&lt;"); break;
				case '>': escaped.append("&gt;"); break;
				case '"': escaped.append("&quot;"); break;
				case '\'': escaped.append("&#39;"); break;
				default: escaped.append(input.charAt(i));
			}
		}
		return escaped.toString();
	}
}
