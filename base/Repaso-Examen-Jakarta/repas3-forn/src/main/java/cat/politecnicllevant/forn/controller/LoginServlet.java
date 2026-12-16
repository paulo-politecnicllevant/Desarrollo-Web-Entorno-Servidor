package cat.politecnicllevant.forn.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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
        // PART 2. Usuaris.autentica(nom, contrasenya)
        //   Incorrecte: 401, els atributs error i nom, i forward a la VISTA
        //   Correcte: id de sessió nou, l'atribut usuari a la sessió, i redirect a /cistella
    }
}
