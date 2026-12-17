package cat.politecnicllevant.forn.controller;

import cat.politecnicllevant.forn.model.Cistella;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * POST /comanda/confirma → la cistella passa a ser la comanda feta, i el client es queda amb la cistella buida.
 *
 * No comprova si el client ha entrat: és sota /comanda/, i AutenticacioFilter ja ho ha fet.
 */
@WebServlet("/comanda/confirma")
public class ConfirmaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession sessio = req.getSession(false);     // segur que existeix: ho ha mirat el filtre
        Cistella cistella = (Cistella) sessio.getAttribute("cistella");

        if (cistella == null || cistella.isBuida()) {
            resp.sendRedirect(req.getContextPath() + "/cistella");
            return;
        }

        sessio.setAttribute("comanda", cistella);       // la mostrarà /comanda/confirmada
        sessio.removeAttribute("cistella");             // el client torna a començar amb la cistella buida

        // Redirect, i no forward: F5 a la pàgina de la comanda no la torna a confirmar
        resp.sendRedirect(req.getContextPath() + "/comanda/confirmada");
    }
}
