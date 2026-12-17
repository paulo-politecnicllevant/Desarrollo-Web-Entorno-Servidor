package cat.politecnicllevant.excursions.controller;

import cat.politecnicllevant.excursions.model.Usuaris;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * GET  /login → el formulari d'entrar
 * POST /login → correcte: el nom a la sessió i redirect a /excursions. Incorrecte: 401 i el formulari
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/login.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nom = Parametres.text(req, "nom");
        String contrasenya = req.getParameter("contrasenya");

        if (!Usuaris.autentica(nom, contrasenya)) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            req.setAttribute("error", "Usuari o contrasenya incorrectes.");
            req.setAttribute("nom", nom);
            req.getRequestDispatcher(VISTA).forward(req, resp);
            return;
        }

        HttpSession sessio = req.getSession();
        req.changeSessionId();
        sessio.setAttribute("usuari", nom);
        resp.sendRedirect(req.getContextPath() + "/excursions");
    }
}
