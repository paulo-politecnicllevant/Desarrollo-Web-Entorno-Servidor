package cat.politecnicllevant.forn.controller;

import cat.politecnicllevant.forn.model.Usuaris;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * GET  /login → el formulari d'entrar
 * POST /login → si el nom i la contrasenya són bons, guardam el nom a la sessió i anam a la cistella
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
        String nom = req.getParameter("nom");
        String contrasenya = req.getParameter("contrasenya");

        if (!Usuaris.autentica(nom, contrasenya)) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);       // 401
            req.setAttribute("error", "Usuari o contrasenya incorrectes.");
            req.setAttribute("nom", nom);                               // la contrasenya no es torna mai
            req.getRequestDispatcher(VISTA).forward(req, resp);
            return;
        }

        HttpSession sessio = req.getSession();      // ha d'existir abans de canviar-li l'id
        req.changeSessionId();                      // id nou en entrar. La sessió és la mateixa: la cistella hi continua
        sessio.setAttribute("usuari", nom);         // això és «haver entrat»

        resp.sendRedirect(req.getContextPath() + "/cistella");
    }
}
