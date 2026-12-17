package cat.politecnicllevant.excursions.controller;

import cat.politecnicllevant.excursions.model.ExcursioModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * POST /socis/apunta amb el paràmetre id → un inscrit més a l'excursió.
 *   L'id no és un nombre: 400. No existeix o és completa: 409. Correcte: redirect a /excursions.
 * És sota /socis/: el filtre ja ha comprovat que ha entrat.
 */
@WebServlet("/socis/apunta")
public class ApuntaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Parametres.enter(req, "id");
        if (id == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'id ha de ser un nombre.");
            return;
        }
        if (!ExcursioModel.instancia().apunta(id)) {
            // 409 Conflict: la petició és correcta, però l'estat de les dades no la permet
            resp.sendError(HttpServletResponse.SC_CONFLICT, "Aquesta excursió no existeix o ja és completa.");
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/excursions");
    }
}
