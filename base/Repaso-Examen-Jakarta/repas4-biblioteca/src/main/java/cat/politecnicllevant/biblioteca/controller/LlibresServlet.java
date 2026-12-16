package cat.politecnicllevant.biblioteca.controller;

import cat.politecnicllevant.biblioteca.model.BibliotecaModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /llibres          → tots els llibres
 * GET /llibres?q=llull  → només els que tenen «llull» al títol o a l'autor
 */
@WebServlet("/llibres")
public class LlibresServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        BibliotecaModel model = BibliotecaModel.instancia();
        String q = Parametres.text(req, "q");

        req.setAttribute("llibres", model.llibres(q));
        req.setAttribute("q", q);
        req.setAttribute("origen", model.origen());
        req.getRequestDispatcher("/WEB-INF/llibres.jsp").forward(req, resp);
    }
}
