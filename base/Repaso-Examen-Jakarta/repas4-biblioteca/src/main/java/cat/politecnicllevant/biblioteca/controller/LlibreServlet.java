package cat.politecnicllevant.biblioteca.controller;

import cat.politecnicllevant.biblioteca.model.BibliotecaModel;
import cat.politecnicllevant.biblioteca.model.Llibre;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** GET /llibre?id=3 → la fitxa d'un llibre. Un id que no és un nombre dona 400, i un que no existeix, 404. */
@WebServlet("/llibre")
public class LlibreServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Parametres.enter(req, "id");
        if (id == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'id ha de ser un nombre.");
            return;
        }
        Llibre llibre = BibliotecaModel.instancia().llibre(id);
        if (llibre == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No hi ha cap llibre amb aquest id.");
            return;
        }
        req.setAttribute("llibre", llibre);
        req.getRequestDispatcher("/WEB-INF/llibre.jsp").forward(req, resp);
    }
}
