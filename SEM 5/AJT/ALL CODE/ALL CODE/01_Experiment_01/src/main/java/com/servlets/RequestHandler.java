package com.servlets;



import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RequestHandler extends HttpServlet {

    // Handles GET requests (from method="get" forms)
    public void doGet(HttpServletRequest request, 
    		HttpServletResponse response)
            throws ServletException, IOException {

        // Set the content type for browser
        response.setContentType("text/html");

        // Writer to send data back to browser
        PrintWriter out = response.getWriter();

        // Fetch data from HTML form
        String name = request.getParameter("uname");
        String email = request.getParameter("uemail");

        // Display output
        out.println("<html><body>");
        out.println("<h2>HTTP Request Handled Successfully!</h2>");
        out.println("<p><b>Name:</b> " + name + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("</body></html>");
    }

   
}
