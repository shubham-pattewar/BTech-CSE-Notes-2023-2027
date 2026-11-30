package com.cookies;



import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/setCookie")
public class SetCookieServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        if (username == null) username = "Guest";

        Cookie userCookie = new Cookie("username", URLEncoder.encode(username, "UTF-8"));
        userCookie.setMaxAge(60 * 60 * 24); // 1 day
        userCookie.setPath(req.getContextPath()); // cookie valid for this app
        userCookie.setHttpOnly(true); // safer: not accessible from JS
        resp.addCookie(userCookie);

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<p>Cookie set for user: " + username + "</p>");
        out.println("<p><a href='index.html'>Back</a> | <a href='readCookie'>Read Cookie</a></p>");
    }
}
