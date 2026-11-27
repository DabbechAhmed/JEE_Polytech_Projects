package fr.univtours.polytech.td2.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.server.UID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CookieServlet", urlPatterns = { "/cookieServlet" })
public class CookieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            PrintWriter out = resp.getWriter();
            Cookie cookie = null;
            for (Cookie c : cookies) {
                if (c.getName().equals("UID")) {
                    cookie = c;
                    
                }
            out.println("<html><head><meta charset=\"UTF-8\"/></head><body>Rebonjour !"+cookie.getValue()+"</body></html>");

            }
        } else {
            UID uid = new UID();
            String idString = uid.toString();
            Cookie cookie = new Cookie("UID", idString);
            resp.addCookie(cookie);
            PrintWriter out = resp.getWriter();
            out.println("<html><head><meta charset=\"UTF-8\"/></head><body>bonjour !</body></html>");

        }

    }

}
