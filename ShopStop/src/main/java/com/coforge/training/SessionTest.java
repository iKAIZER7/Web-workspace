package com.coforge.training;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class SessionTest
 */
@WebServlet("/SessionTest")
public class SessionTest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SessionTest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();
          
        //get the values from the request
        String country = request.getParameter("country");
        
        // Use existing session
        HttpSession session=request.getSession(false);
        
        String sessId=session.getId();
        
        //get username from session
        String user=(String)session.getAttribute("user");
        
      //get email from session
        String email=(String)session.getAttribute("email");
        
        
        out.println("<h2>This is your name get from the session::"+user+"</h2>");
        out.println("<h2>This is your emailId get from the session::"+email+"</h2>");
        
        out.println("<h2>This is your country it shows null because it is not in session ::"+country+"</h2>");
        out.println("<h2>This is the sessionId value :::"+sessId+"</h2>");
        out.flush();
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
