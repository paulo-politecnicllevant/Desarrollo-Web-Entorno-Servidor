package cat.politecnicllevant.forn.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * GET /comanda/confirmada → la darrera comanda feta. La vista la llegeix de la sessió: ${sessionScope.comanda}.
 * Si encara no n'ha feta cap, a la llista de productes.
 */
@WebServlet("/comanda/confirmada")
public class ConfirmadaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Sota /comanda/, el filtre ja ha comprovat que hi ha sessió i usuari. Però, mentre el filtre no hi és,
        // sense aquesta comprovació un client sense sessió provocaria un NullPointerException (500)
        HttpSession sessio = req.getSession(false);
        if (sessio == null || sessio.getAttribute("comanda") == null) {
            resp.sendRedirect(req.getContextPath() + "/productes");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/confirmada.jsp").forward(req, resp);
    }
}
