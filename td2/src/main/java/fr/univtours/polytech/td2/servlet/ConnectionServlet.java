package fr.univtours.polytech.td2.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "ConnectionServlet", urlPatterns = { "/connection" })
public class ConnectionServlet extends HttpServlet {

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        RequestDispatcher dispatcher=request.getRequestDispatcher("premierFormulaire.html");

        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String motDePasse =req.getParameter("mdp");

        if("password".equals(motDePasse)){
            resp.sendRedirect("salut.html");

        }else{
            resp.sendRedirect("erreurConnexion.html");
        }
    }

}
