package com.example;

 

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Do not create new session if not exist: getSession(false)
        HttpSession session = req.getSession(false);
        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if (session == null) {
            out.println("<p>No active session. Please <a href='login.html'>login</a>.</p>");
            return;
        }

        String username = (String) session.getAttribute("username");
        if (username == null) {
            out.println("<p>Session exists but no username stored.</p>");
        } else {
            out.println("<p>Welcome, " + escapeHtml(username) + ".</p>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p><a href='" + resp.encodeURL("logout") + "'>Logout</a></p>");
        }
    }

    private String escapeHtml(String s) {
        if (s==null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
}

