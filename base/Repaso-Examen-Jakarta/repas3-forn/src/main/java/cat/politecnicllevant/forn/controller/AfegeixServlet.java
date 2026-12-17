package cat.politecnicllevant.forn.controller;

import cat.politecnicllevant.forn.model.Cistella;
import cat.politecnicllevant.forn.model.Producte;
import cat.politecnicllevant.forn.model.ProducteModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * POST /afegeix amb el paràmetre id → una unitat més d'aquest producte a la cistella del client.
 * No cal haver entrat: la cistella és de la sessió, no de l'usuari.
 */
@WebServlet("/afegeix")
public class AfegeixServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Producte producte = ProducteModel.instancia().producte(req.getParameter("id"));
        if (producte == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Aquest producte no existeix.");
            return;
        }

        // Sense false: si el client encara no té sessió, li'n cream una. Tomcat li envia la galeta JSESSIONID
        HttpSession sessio = req.getSession();

        // La primera vegada no hi ha cistella: la cream i la guardam a la sessió
        Cistella cistella = (Cistella) sessio.getAttribute("cistella");
        if (cistella == null) {
            cistella = new Cistella();
            sessio.setAttribute("cistella", cistella);
        }

        // La cistella de la sessió és un objecte: el canviam i ja està, no cal tornar-lo a guardar
        cistella.afegeix(producte);

        // Post/Redirect/Get: F5 a la llista no torna a afegir el producte
        resp.sendRedirect(req.getContextPath() + "/productes");
    }
}
