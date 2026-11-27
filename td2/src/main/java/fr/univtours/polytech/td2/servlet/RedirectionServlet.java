package fr.univtours.polytech.td2.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RedirectionServlet", urlPatterns = { "/redirection" })
public class RedirectionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("choixPage.html");

        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String pageToRedirect = req.getParameter("page");

        if ("page1.html".equals(pageToRedirect)
                || "page2.html".equals(pageToRedirect)
                || "page3.html".equals(pageToRedirect)) {
            resp.sendRedirect(pageToRedirect);
        } else {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Page invalide");
        }
    }
}
