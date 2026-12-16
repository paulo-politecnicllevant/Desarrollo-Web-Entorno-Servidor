package cat.politecnicllevant.biblioteca.controller;

import cat.politecnicllevant.biblioteca.model.BibliotecaModel;
import cat.politecnicllevant.biblioteca.model.Llibre;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * GET  /nou → el formulari buit
 * POST /nou → el model valida i guarda. Amb errors: 400 i el formulari. Correcte: redirect a /llibres
 */
@WebServlet("/nou")
public class NouLlibreServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/nou.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Llibre llibre = new Llibre();
        llibre.setTitol(Parametres.text(req, "titol"));
        llibre.setAutor(Parametres.text(req, "autor"));
        llibre.setAny(Parametres.enter(req, "any"));

        List<String> errors = BibliotecaModel.instancia().afegeix(llibre);
        if (!errors.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errors", errors);
            req.setAttribute("llibre", llibre);
            req.getRequestDispatcher(VISTA).forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/llibres");
    }
}
