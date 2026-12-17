package cat.politecnicllevant.platges.controller;

import cat.politecnicllevant.platges.model.PlatjaModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /platges             → totes les platges
 * GET /platges?municipi=X  → només les del municipi X
 *
 * El Servlet no escriu HTML: deixa les dades a la petició (atributs) i fa un forward a la JSP.
 */
@WebServlet("/platges")
public class PlatgesServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/platges.jsp";

    private PlatjaModel model;

    @Override
    public void init() {
        model = PlatjaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String municipi = req.getParameter("municipi");     // null si no hi és

        req.setAttribute("platges", model.platges(municipi));
        req.setAttribute("municipis", model.municipis());
        req.setAttribute("municipi", municipi);             // perquè el desplegable el mostri triat

        // Forward: és la mateixa petició, i la URL del navegador continua essent /platges
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }
}
