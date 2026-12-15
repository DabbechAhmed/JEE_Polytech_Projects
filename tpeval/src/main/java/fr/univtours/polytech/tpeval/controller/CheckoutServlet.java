package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import fr.univtours.polytech.tpeval.business.BookingService;
import fr.univtours.polytech.tpeval.model.Booking;
import fr.univtours.polytech.tpeval.model.BookingCart;
import fr.univtours.polytech.tpeval.model.GymClass;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @EJB
    private BookingService bookingService;

      @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        BookingCart cart = null;

        if (session != null) {
            cart = (BookingCart) session.getAttribute("cart");
        }

        // Vérifier si le panier est vide
        if (cart == null || cart.getClasses().isEmpty()) {

            request.setAttribute("errorMessage",
                    "Your cart is empty.");

        // Vérifier le nombre maximum de séances
        } else if (cart.getClasses().size() > 3) {

            request.setAttribute("errorMessage",
                    "You cannot book more than 3 classes.");

        } else {

            request.setAttribute("classes", cart.getClasses());
            request.setAttribute("totalPrice", cart.getTotalPrice());
        }

        request.getRequestDispatcher("/checkout.jsp")
               .forward(request, response);
    }

    @Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession(false);

    BookingCart cart = null;

    if (session != null) {
        cart = (BookingCart) session.getAttribute("cart");
    }

    // Vérifier si le panier est vide
    if (cart == null || cart.getClasses().isEmpty()) {

        request.setAttribute("errorMessage",
                "Your cart is empty.");

        request.getRequestDispatcher("/checkout.jsp")
               .forward(request, response);
        return;
    }

    // Vérifier le nombre maximum de séances
    if (cart.getClasses().size() > 3) {

        request.setAttribute("errorMessage",
                "You cannot book more than 3 classes.");

        request.getRequestDispatcher("/checkout.jsp")
               .forward(request, response);
        return;
    }

    // Récupérer les informations du membre
    String memberName = request.getParameter("memberName");
    String memberEmail = request.getParameter("memberEmail");

    // Vérifier les informations côté serveur
    if (memberName == null || memberName.isBlank()
            || memberEmail == null || memberEmail.isBlank()) {

        request.setAttribute("errorMessage",
                "Name and email are required.");

        request.getRequestDispatcher("/checkout.jsp")
               .forward(request, response);
        return;
    }

    // Créer une liste de réservations
    List<Booking> bookings = new ArrayList<>();

    for (GymClass gc : cart.getClasses()) {

        Booking booking = new Booking();

        booking.setMemberName(memberName.trim());
        booking.setMemberEmail(memberEmail.trim());
        booking.setClassId(gc.getId());
        booking.setClassName(gc.getName());
        booking.setPrice(gc.getPrice());
        booking.setBookingDate(LocalDateTime.now());

        bookings.add(booking);
    }

    // Enregistrer toutes les réservations avec JPA
    bookingService.saveAll(bookings);

    // Préparer les informations pour la confirmation
    request.setAttribute("bookings", bookings);
    request.setAttribute("totalPrice", cart.getTotalPrice());

    // Vider la session
    session.invalidate();

    // Afficher la confirmation
    request.getRequestDispatcher("/confirmation.jsp")
           .forward(request, response);
}

    

}
