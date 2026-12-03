package in.ioi.pw.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/first")
public class MyServlet implements Servlet {
	
	static {
		System.out.println("Class Loaded...");
	}
    /**
     * Default constructor. 
     */
    public MyServlet() {
        // TODO Auto-generated constructor stub
    	System.out.println("*****servlet instantitation*****");
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("*****servlet Intialization*****");
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("*****servlet deinstantitation*****");
	}

	/**
	 * @see Servlet#getServletConfig()
	 */
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @see Servlet#getServletInfo()
	 */
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null; 
	}

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		System.out.println("servicing");
		System.out.println(request.hashCode());
		System.out.println(request.hashCode());
		System.out.println(response.hashCode());
		
		System.out.println(this.getServletInfo());
		PrintWriter out = response.getWriter();
		out.println("<html><head><title>SERVER Response</title></head>");
		out.println("<body>");
		out.println("<marquee>Welcome to the world of webapplication</marquee>");
		out.println("</body>");
		out.println("</html>");
		
		out.close();
	}

}
