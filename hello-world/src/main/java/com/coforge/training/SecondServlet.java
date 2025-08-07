package com.coforge.training;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

/**
 * Servlet implementation class SecondServlet
 */
@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SecondServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<!DOCTYPE html>");
		out.println("<html>");
		 out.println("<head>");
	        out.println("<title>Servlet Request Methods</title>");
	        out.println("<style>");
	        out.println("body { font-family: Arial, sans-serif; margin: 20px; }");
	        out.println("h1 { color: #333; }");
	        out.println("table { border-collapse: collapse; width: 80%; margin: 20px 0; }");
	        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
	        out.println("th { background-color: #f2f2f2; }");
	        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
	        out.println("</style>");
	        out.println("</head>");
	        
		out.println("<body>");
		out.println("<body>");
		out.println("<h1>Welcome to Second Servlet!</h1>");
		out.println("<p>This is your second servlet application.</p>");
		out.println("<p>Request Methode: " + request.getMethod()+ "</p>");
		out.println("<p>Request URI: " + request.getRequestURI() + "</p>");
		out.println("<p>Request Protocol: " + request.getProtocol() + "</p>");
		out.println("<p>Request Remote Address: " + request.getRemoteAddr() + "</p>");
		out.println("<table>");
		out.println("<tr><th>Header Name</th><th>Header Value</th></tr>");
		
		 // Create a table to display all headers
        out.println("<table>");
        out.println("<tr><th>Header Name</th><th>Header Value</th></tr>");
        
		 // Get all header names
        Enumeration<String> headerNames = request.getHeaderNames();
        
        // Iterate through all headers
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            
            out.println("<tr>");
            out.println("<td>" + headerName + "</td>");
            out.println("<td>" + headerValue + "</td>");
            out.println("</tr>");
        }
        
        out.println("</table>");
		out.println("</body>");
		out.println("</html>");
		out.close();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
