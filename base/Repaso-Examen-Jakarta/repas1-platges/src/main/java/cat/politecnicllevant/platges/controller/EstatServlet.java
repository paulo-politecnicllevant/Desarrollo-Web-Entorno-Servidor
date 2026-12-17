package cat.politecnicllevant.platges.controller;

import cat.politecnicllevant.platges.model.PlatjaModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /estat → una sola línia de text pla, sense cap JSP: «6 platges, 2 plenes».
 * Només hi ha doGet: un POST a /estat dona 405, i això ho fa HttpServlet tot sol.
 */
@WebServlet("/estat")
public class EstatServlet extends HttpServlet {

    private PlatjaModel model;

    @Override
    public void init() {
        model = PlatjaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // Primer el tipus i la codificació, i després escriure. Si no, el navegador no sabria què rep
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println(model.platges().size() + " platges, " + model.plenes() + " plenes");
    }
}
