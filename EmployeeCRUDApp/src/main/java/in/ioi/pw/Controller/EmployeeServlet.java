package in.ioi.pw.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import in.ioi.pw.Model.Employee;
import in.ioi.pw.Service.EmployeeService;
import in.ioi.pw.Service.EmployeeServiceImpl;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns ="/employee/*",loadOnStartup=1)
public class EmployeeServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	EmployeeService service;
	@Override
	public void init() {
		ServletContext context = getServletContext();
		Connection con = (Connection) context.getAttribute("dbConnection");
		service = new EmployeeServiceImpl(con);
	}

	@Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		

    	String path = request.getPathInfo();
    	if("/delete".equals(path)) {
			deleteEmployee(request, response);
		} else if("/insert".equals(path)) {
			insertEmployee(request,response);
		} else if("/update".equals(path)) {
			updateEmployee(request, response);
		}
    }
	@Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		System.out.println(request.getMethod());
		System.out.println(request.getRequestURL());
		System.out.println(request.getRequestURI());
		System.out.println(request.getContextPath());
		System.out.println(request.getServletPath());
		System.out.println(request.getPathInfo());
		System.out.println(request.getQueryString());
		System.out.println(request.getScheme());
		System.out.println(request.getProtocol());
		System.out.println(request.getServerName());
		System.out.println(request.getServerPort());
		System.out.println(request.getRemoteAddr());
		System.out.println(request.getParameterMap());
		System.out.println(request);
		String path = request.getPathInfo();
		if ("/find".equals(path)) {
			findEmployee(request, response);
		} else if ("/update".equals(path)) {
			showUpdateForm(request, response);
		}
	}


	private void insertEmployee(HttpServletRequest request,HttpServletResponse response)  throws ServletException, IOException {
		String name = request.getParameter("ename");
		String esal = request.getParameter("esal");
		String add = request.getParameter("eaddr");

		double salary = Double.parseDouble(esal);

        Employee emp = new Employee();

        emp.setEname(name);
        emp.setEsal(salary);
        emp.setEaddr(add);


        boolean status = service.saveEmployee(emp);

        if(status) {
        	response.sendRedirect(request.getContextPath() + "/insert-success.html");
        }
        else {
        	response.sendRedirect(request.getContextPath() + "/insert-failure.html");
        }
	}
	private void findEmployee(HttpServletRequest request,HttpServletResponse response)  throws ServletException, IOException {
		int eid = Integer.parseInt(request.getParameter("eid"));
		Employee emp = service.find(eid);
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter pw = response.getWriter();
		pw.println("<html><body>");
		if(emp==null) {
			pw.println("The record for employee " + eid + " is not found");
		}else {
			pw.println("ID: " + emp.getEid() + "<br>");
			pw.println("Name: " + escapeHtml(emp.getEname()) + "<br>");
			pw.println("Salary: " + emp.getEsal() + "<br>");
			pw.println("Address: " + escapeHtml(emp.getEaddr()) + "<br>");
		}
		pw.println("<br><a href=\"" + request.getContextPath() + "/index.html\">Home</a>");
		pw.println("</body></html>");
	}
	private void showUpdateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter pw = response.getWriter();
		String contextPath = request.getContextPath();
		String eidParam = request.getParameter("eid");

		pw.println("<!DOCTYPE html>");
		pw.println("<html lang=\"en\"><head><meta charset=\"UTF-8\"><title>Update Employee</title></head><body>");
		pw.println("<h2>Update Employee</h2>");

		if (eidParam == null || eidParam.trim().isEmpty()) {
			pw.println("<p>Employee ID is required.</p>");
			pw.println("<a href=\"" + contextPath + "/update.html\">Back to Update</a> | ");
			pw.println("<a href=\"" + contextPath + "/index.html\">Home</a>");
			pw.println("</body></html>");
			return;
		}

		int eid;
		try {
			eid = Integer.parseInt(eidParam.trim());
		} catch (NumberFormatException e) {
			pw.println("<p>Invalid Employee ID.</p>");
			pw.println("<a href=\"" + contextPath + "/update.html\">Back to Update</a> | ");
			pw.println("<a href=\"" + contextPath + "/index.html\">Home</a>");
			pw.println("</body></html>");
			return;
		}

		Employee emp = service.find(eid);
		if (emp == null) {
			pw.println("<p>The record for employee " + eid + " is not found.</p>");
			pw.println("<a href=\"" + contextPath + "/update.html\">Try Another ID</a> | ");
			pw.println("<a href=\"" + contextPath + "/index.html\">Home</a>");
		} else {
			pw.println("<form action=\"" + contextPath + "/employee/update\" method=\"post\">");
			pw.println("<label for=\"eid\">Employee ID:</label>");
			pw.println("<input type=\"number\" id=\"eid\" name=\"eid\" value=\"" + emp.getEid() + "\" readonly><br><br>");
			pw.println("<label for=\"ename\">Name:</label>");
			pw.println("<input type=\"text\" id=\"ename\" name=\"ename\" value=\"" + escapeHtml(emp.getEname()) + "\" required><br><br>");
			pw.println("<label for=\"esal\">Salary:</label>");
			pw.println("<input type=\"number\" step=\"any\" id=\"esal\" name=\"esal\" value=\"" + emp.getEsal() + "\" required><br><br>");
			pw.println("<label for=\"eaddr\">Address:</label>");
			pw.println("<input type=\"text\" id=\"eaddr\" name=\"eaddr\" value=\"" + escapeHtml(emp.getEaddr()) + "\" required><br><br>");
			pw.println("<input type=\"submit\" value=\"Update\">");
			pw.println("</form>");
			pw.println("<br><a href=\"" + contextPath + "/update.html\">Search Another ID</a> | ");
			pw.println("<a href=\"" + contextPath + "/index.html\">Back to Home</a>");
		}
		pw.println("</body></html>");
	}

	private String escapeHtml(String value) {
		if (value == null) {
			return "";
		}
		return value
				.replace("&", "&amp;")
				.replace("<", "&lt;")
				.replace(">", "&gt;")
				.replace("\"", "&quot;")
				.replace("'", "&#39;");
	}

	private void updateEmployee(HttpServletRequest request,HttpServletResponse response)  throws ServletException, IOException {
		int eid = Integer.parseInt(request.getParameter("eid"));
		String name = request.getParameter("ename");
		double salary = Double.parseDouble(request.getParameter("esal"));
		String add = request.getParameter("eaddr");

		Employee emp = new Employee(eid, name, salary, add);
		boolean status = service.update(emp);
		if(status) {
			response.sendRedirect(request.getContextPath() + "/update-success.html");
		}else {
			response.sendRedirect(request.getContextPath() + "/update-failure.html");
		}
	}
	private void deleteEmployee(HttpServletRequest request,HttpServletResponse response)  throws ServletException, IOException {
		int eid = Integer.parseInt(request.getParameter("eid"));
		boolean status = service.delete(eid);
		if(status) {
			response.sendRedirect(request.getContextPath() + "/delete-Success.html");

		}else {
			response.sendRedirect(request.getContextPath() + "/delete-failer.html");
		}
	}

}