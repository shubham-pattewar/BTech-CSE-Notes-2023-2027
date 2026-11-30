package com.example;

 

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/start")
public class StartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null) name = "Guest";

        // If you want to maintain a session without cookies,
        // use response.encodeURL which appends jsessionid when needed:
        String url = resp.encodeURL("welcome?user=" + URLEncoder.encode(name, "UTF-8"));

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<p><a href='" + url + "'>Continue to Welcome</a></p>");
    }
}
