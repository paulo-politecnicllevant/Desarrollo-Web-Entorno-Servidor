package cat.politecnicllevant.padel.controller;

import cat.politecnicllevant.padel.model.Reserva;
import cat.politecnicllevant.padel.model.ReservaModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * GET  /reserves → la llista de reserves i el formulari d'una de nova
 * POST /reserves → paràmetres → Reserva → el model la valida i la guarda
 *                  Amb errors: 400 i forward a la vista. Correcta: redirect a GET /reserves (Post/Redirect/Get)
 */
@WebServlet("/reserves")
public class ReservesServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/reserves.jsp";

    private ReservaModel model;

    @Override
    public void init() {
        model = ReservaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        mostra(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Del text de la petició a un objecte del model
        Reserva reserva = new Reserva();
        reserva.setNom(Parametres.text(req, "nom"));
        reserva.setPista(Parametres.enter(req, "pista"));
        reserva.setHora(Parametres.enter(req, "hora"));

        // 2. Les regles i el guardar són del model, no del Servlet
        List<String> errors = model.afegeix(reserva);

        // 3. Amb errors: FORWARD. És la mateixa petició, i la vista encara té els errors i el que s'havia escrit
        if (!errors.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);     // 400: la petició no era correcta
            req.setAttribute("errors", errors);
            req.setAttribute("nova", reserva);
            mostra(req, resp);
            return;
        }

        // 4. Guardada: REDIRECT. El navegador fa un GET nou, i F5 ja no torna a enviar el POST
        resp.sendRedirect(req.getContextPath() + "/reserves");
    }

    /** La llista sempre fa falta: tant al GET com quan el POST torna el formulari amb errors. */
    private void mostra(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("reserves", model.reserves());
        req.getRequestDispatcher(VISTA).forward(req, resp);
    }
}
