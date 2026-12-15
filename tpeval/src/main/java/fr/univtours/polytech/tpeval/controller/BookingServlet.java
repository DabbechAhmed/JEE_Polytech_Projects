package fr.univtours.polytech.tpeval.controller;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;
import fr.univtours.polytech.tpeval.model.BookingCart;
import fr.univtours.polytech.tpeval.model.GymClass;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(urlPatterns = { "/book", "/cancel", "/cart" })
public class BookingServlet extends HttpServlet {

    @EJB
    private GymClassDAO gymClassDAO;

    private BookingCart getOrCreateCart(HttpSession session) {

        BookingCart cart = (BookingCart) session.getAttribute("cart");

        if (cart == null) {
            cart = new BookingCart();
            session.setAttribute("cart", cart);
        }

        return cart;
    }

    private void showError(HttpServletRequest request,
            HttpServletResponse response,
            String message)
            throws ServletException, IOException {

        request.setAttribute("errorMessage", message);
        request.setAttribute("classes", gymClassDAO.findAll());

        request.getRequestDispatcher("/catalog.jsp")
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if ("/cart".equals(path)) {
            getOrCreateCart(request.getSession());

            request.getRequestDispatcher("/cart.jsp")
                    .forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        HttpSession session = request.getSession();
        BookingCart cart = getOrCreateCart(session);
        int classId;
        try {
            classId = Integer.parseInt(
                    request.getParameter("classId"));
        } catch (NumberFormatException e) {
            showError(request, response, "Invalid class ID.");
            return;
        }

        if ("/book".equals(path)) {

            
            try {
                classId = Integer.parseInt(
                        request.getParameter("classId"));
            } catch (NumberFormatException e) {
                showError(request, response, "Invalid class ID.");
                return;
            }

            // Vérifier si la séance est déjà dans le panier
            if (cart.contains(classId)) {
                showError(request, response,
                        "You have already booked this class.");
                return;
            }

            // Récupérer la séance
            GymClass gymClass = gymClassDAO.findById(classId);

            if (gymClass == null) {
                showError(request, response, "Class not found.");
                return;
            }

            // Décrémenter les places disponibles
            boolean updated = gymClassDAO.decrementSpots(classId);

            if (!updated) {
                showError(request, response,
                        "This class is full or unavailable.");
                return;
            }

            // Ajouter la séance au panier
            cart.addClass(gymClass);

            // Redirection vers le panier
            response.sendRedirect(
                    request.getContextPath() + "/cart");

        } else if ("/cancel".equals(path)) {

            if (cart.contains(classId)) {

                boolean updated = gymClassDAO.incrementSpots(classId);

                if (!updated) {
                    response.sendError(
                            HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Unable to cancel the booking.");
                    return;
                }

                cart.removeClass(classId);
            }

            response.sendRedirect(
                    request.getContextPath() + "/cart");
        } else {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }
}