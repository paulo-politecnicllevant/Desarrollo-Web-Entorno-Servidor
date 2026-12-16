package cat.politecnicllevant.biblioteca.controller;

import cat.politecnicllevant.biblioteca.model.BibliotecaModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** POST /prestec amb el paràmetre id → el presta o el retorna. 400 si l'id no és un nombre, 404 si no existeix. */
@WebServlet("/prestec")
public class PrestecServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Parametres.enter(req, "id");
        if (id == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'id ha de ser un nombre.");
            return;
        }
        if (!BibliotecaModel.instancia().canviaPrestec(id)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No hi ha cap llibre amb aquest id.");
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/llibres");
    }
}
