package com.collaboration;


import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        String name = request.getParameter("user");
        request.setAttribute("username", name);

        // Get RequestDispatcher for SecondServlet
        RequestDispatcher rd = request.getRequestDispatcher("SecondServlet");
        rd.forward(request, response);  // forward request and response
    }
}
