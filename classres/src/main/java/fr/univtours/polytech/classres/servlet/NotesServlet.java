package fr.univtours.polytech.classres.servlet;

import java.io.IOException;
import java.util.List;

import fr.univtours.polytech.classres.buisness.NoteBusiness;
import fr.univtours.polytech.classres.buisness.NoteBusinessImpl;
import fr.univtours.polytech.classres.model.ResultBean;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/notes")
public class NotesServlet extends HttpServlet {

    private NoteBusiness business;

    @Override
    public void init() throws ServletException {
        business = new NoteBusinessImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<ResultBean> results = business.getResultsList();

        request.setAttribute("RESULTS_LIST", results);
        request.setAttribute("RESULTS_MEAN", business.computeMean(results));

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/notes.jsp");
        dispatcher.forward(request, response);
    }



    

}
