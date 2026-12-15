package fr.univtours.polytech.tpeval.controller;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;

import fr.univtours.polytech.tpeval.model.GymClass;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    @EJB
    private GymClassDAO gymClassDAO;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<GymClass> classes = gymClassDAO.findAll();
        request.setAttribute("classes", classes);
        request.getRequestDispatcher("/catalog.jsp").forward(request, response);
    }
}