package com.coforge.training;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ResponseMethodsDemo
 */
@WebServlet("/shreya")
public class ResponseMethodsDemo extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ResponseMethodsDemo() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<html>");
		out.println("<head><title>Response Methods Demo</title></head>");
		out.println("<body>");
		out.println("<h1>Welcome to the Response Methods Demo</h1>");
		out.println("<p>This servlet demonstrates various response methods.</p>");
		out.println("<p>Response Status: " + response.getStatus() + "</p>");
		out.println("<p>Response Content Type: " + response.getContentType() + "</p>");
		out.println("<p>Response Character Encoding: " + response.getCharacterEncoding() + "</p>");
		out.println("<p>Response Locale: " + response.getLocale() + "</p>");
		out.println("<p>Response Buffer Size: " + response.getBufferSize() + "</p>");
		out.println("<p>Response Headers:</p>");
		
		// Create a table to display all headers
        out.println("<table>");
        out.println("<tr><th>Header Name</th><th>Header Value</th></tr>");
		
		out.println("</body>");
		out.println("</html>");
		out.close();
		out.flush();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
