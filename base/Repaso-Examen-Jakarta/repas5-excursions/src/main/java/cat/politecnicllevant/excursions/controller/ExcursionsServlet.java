package cat.politecnicllevant.excursions.controller;

import cat.politecnicllevant.excursions.model.ExcursioModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** GET /excursions → la llista d'excursions. És pública: no passa per cap filtre. */
@WebServlet("/excursions")
public class ExcursionsServlet extends HttpServlet {

    private ExcursioModel model;

    @Override
    public void init() {
        model = ExcursioModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("excursions", model.excursions());

        // false: només volem saber si ha entrat. A qui només mira no li cream cap sessió
        HttpSession sessio = req.getSession(false);
        if (sessio != null) {
            req.setAttribute("usuari", sessio.getAttribute("usuari"));     // null si no ha entrat
        }
        req.getRequestDispatcher("/WEB-INF/excursions.jsp").forward(req, resp);
    }
}
