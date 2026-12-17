package cat.politecnicllevant.excursions.controller;

import cat.politecnicllevant.excursions.model.Excursio;
import cat.politecnicllevant.excursions.model.ExcursioModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * GET  /socis/nova → el formulari buit
 * POST /socis/nova → amb errors: 400 i el formulari amb el que s'havia escrit. Correcte: redirect a /excursions
 */
@WebServlet("/socis/nova")
public class NovaExcursioServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/nova.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Excursio excursio = new Excursio();
        excursio.setNom(Parametres.text(req, "nom"));
        excursio.setZona(Parametres.text(req, "zona"));
        excursio.setDia(Parametres.data(req, "dia"));
        excursio.setPlaces(Parametres.enter(req, "places"));

        List<String> errors = ExcursioModel.instancia().afegeix(excursio);
        if (!errors.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errors", errors);
            req.setAttribute("excursio", excursio);
            req.getRequestDispatcher(VISTA).forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/excursions");
    }
}
