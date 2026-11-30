package com.example;
 

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        if (username == null) username = "Guest";

        // Create session and set attribute
        HttpSession session = req.getSession(true);
        session.setAttribute("username", username);
        session.setMaxInactiveInterval(60*10); // 10 minutes

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<p>Logged in as: " + escapeHtml(username) + "</p>");
        // Use encodeURL to include jsessionid when cookies disabled
        out.println("<p><a href='" + resp.encodeURL("profile") + "'>Go to Profile</a></p>");
    }

    private String escapeHtml(String s) {
        if (s==null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
}
