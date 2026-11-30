package com.collaboration;



	import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

	@WebServlet("/SecondServlet")
	public class SecondServlet extends HttpServlet {
	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        String name = (String) request.getAttribute("username");
	        out.println("<h3>Hello, " + name + " — forwarded successfully!</h3>");
	    }
	}


