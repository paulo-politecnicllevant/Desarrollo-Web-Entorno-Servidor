package cat.politecnicllevant.platges.controller;

import cat.politecnicllevant.platges.model.Platja;
import cat.politecnicllevant.platges.model.PlatjaModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /platja?id=6 → la fitxa d'una platja.
 *   Sense id, o un id que no és un nombre → 400: la petició és incorrecta.
 *   Un id que no existeix                  → 404: el que es demana no hi és.
 */
@WebServlet("/platja")
public class PlatjaServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/platja.jsp";

    private PlatjaModel model;

    @Override
    public void init() {
        model = PlatjaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id;
        try {
            id = Integer.parseInt(req.getParameter("id"));    // parseInt(null) també llança l'excepció
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'id ha de ser un nombre.");
            return;                                            // sense return, el mètode continuaria
        }

        Platja platja = model.platja(id);
        if (platja == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No hi ha cap platja amb aquest id.");
            return;
        }

        req.setAttribute("platja", platja);
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }
}
