package fr.univtours.polytech.tpeval.controller;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;
import fr.univtours.polytech.tpeval.model.BookingCart;
import fr.univtours.polytech.tpeval.model.GymClass;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(urlPatterns = {"/book", "/cancel", "/cart"})
public class BookingServlet extends HttpServlet {

    private GymClassDAO gymClassDAO = new GymClassDAO();

    private BookingCart getOrCreateCart(HttpSession session) {
        BookingCart cart = (BookingCart) session.getAttribute("cart");
        if (cart == null) {
            cart = new BookingCart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/cart".equals(path)) {
            getOrCreateCart(request.getSession());
            request.getRequestDispatcher("/cart.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        HttpSession session = request.getSession();
        BookingCart cart = getOrCreateCart(session);

        String classIdParam = request.getParameter("classId");
        if (classIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/catalog");
            return;
        }
        int classId = Integer.parseInt(classIdParam);

        if ("/book".equals(path)) {
            // Règle 1 : Empêcher de réserver deux fois le même cours
            if (cart.containsClass(classId)) {
                request.setAttribute("errorMessage", "You have already booked this class.");
                request.setAttribute("classes", gymClassDAO.findAll());
                request.getRequestDispatcher("/catalog.jsp").forward(request, response);
                return;
            }

            // Règle 2 : Décrémenter en BDD uniquement s'il reste des places (> 0)
            boolean updated = gymClassDAO.decrementSpots(classId);
            if (!updated) {
                request.setAttribute("errorMessage", "This class is already full.");
                request.setAttribute("classes", gymClassDAO.findAll());
                request.getRequestDispatcher("/catalog.jsp").forward(request, response);
                return;
            }

            // Ajout au panier et redirection vers /cart
            GymClass bookedClass = gymClassDAO.findById(classId);
            if (bookedClass != null) {
                cart.addClass(bookedClass);
            }
            response.sendRedirect(request.getContextPath() + "/cart");

        } else if ("/cancel".equals(path)) {
            // Retirer du panier et rendre la place en BDD
            if (cart.containsClass(classId)) {
                cart.removeClass(classId);
                gymClassDAO.incrementSpots(classId);
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        }
    }
}