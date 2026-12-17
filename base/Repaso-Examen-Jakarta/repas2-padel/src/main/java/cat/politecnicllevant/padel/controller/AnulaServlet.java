package cat.politecnicllevant.padel.controller;

import cat.politecnicllevant.padel.model.ReservaModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * POST /anula amb el paràmetre id → anul·la la reserva i torna a la llista.
 * Només POST: anul·lar canvia les dades. Un GET /anula dona 405.
 */
@WebServlet("/anula")
public class AnulaServlet extends HttpServlet {

    private ReservaModel model;

    @Override
    public void init() {
        model = ReservaModel.instancia();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Parametres.enter(req, "id");
        if (id == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta l'id de la reserva, o no és un nombre.");
            return;
        }

        model.anula(id);

        // També aquí Post/Redirect/Get: després d'un POST que canvia dades, sempre un redirect
        resp.sendRedirect(req.getContextPath() + "/reserves");
    }
}
