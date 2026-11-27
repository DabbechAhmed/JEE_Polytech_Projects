package fr.univtours.polytech.td3.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "listeServlet", urlPatterns = "/liste")
public class ListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("LISTE", new ArrayList<String>());
        req.getRequestDispatcher("afficheListe.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer taille = Integer.parseInt(req.getParameter("taille"));
        List<String> liste = new ArrayList<String>();
        for (int i = 0; i < taille; i++) {
            liste.add("Bonjour !");
        }
        req.setAttribute("LISTE", liste);
        req.getRequestDispatcher("afficheListe.jsp").forward(req, resp);
    }

}
