package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.util.List;

import fr.univtours.polytech.tpeval.business.BookingService;
import fr.univtours.polytech.tpeval.model.Booking;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/history")
public class HistoryServlet extends HttpServlet {

    @EJB
    private BookingService bookingService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        if (email != null && !email.isBlank()) {

            List<Booking> bookings =
                    bookingService.findByEmail(email.trim());

            int totalPrice = bookings.stream()
                    .mapToInt(Booking::getPrice)
                    .sum();

            request.setAttribute("bookings", bookings);
            request.setAttribute("totalPrice", totalPrice);
            request.setAttribute("email", email.trim());
        }

        request.getRequestDispatcher("/history.jsp")
               .forward(request, response);
    }

    


}
