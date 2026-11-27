package fr.univtours.polytech.boutique.controller;

import java.io.IOException;

import fr.univtours.polytech.boutique.buisness.StoreBusiness;
import fr.univtours.polytech.boutique.buisness.StoreBusinessImpl;
import fr.univtours.polytech.boutique.model.CartBean;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "storeServlet", urlPatterns = "/store")
public class StoreServlet extends HttpServlet {

    private StoreBusiness storeBusiness;

    @Override
    public void init() throws ServletException {
        this.storeBusiness = new StoreBusinessImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        CartBean cart = new CartBean();
        req.setAttribute("USER_CART", cart);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("store.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String penNumber = request.getParameter("penNb");
        String feltNumber = request.getParameter("feltNb");
        String rubberNumber = request.getParameter("rubberNb");

        CartBean cart = new CartBean();

        cart.setPenNumber(Integer.parseInt(penNumber));
        cart.setFeltNumber(Integer.parseInt(feltNumber));
        cart.setRubberNumber(Integer.parseInt(rubberNumber));

        this.storeBusiness.computePrices(cart);

        request.setAttribute("USER_CART", cart);

        RequestDispatcher dispatcher = request.getRequestDispatcher("store.jsp");
        dispatcher.forward(request, response);

    }

}
