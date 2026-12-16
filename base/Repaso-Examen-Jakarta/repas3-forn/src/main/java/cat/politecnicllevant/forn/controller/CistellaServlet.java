package cat.politecnicllevant.forn.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /cistella → la cistella del client. No cal passar-li res: la vista llegeix la cistella
 * directament de la sessió, amb ${sessionScope.cistella}.
 */
@WebServlet("/cistella")
public class CistellaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/cistella.jsp").forward(req, resp);
    }
}
