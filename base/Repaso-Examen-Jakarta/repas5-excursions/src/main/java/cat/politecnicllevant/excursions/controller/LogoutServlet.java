package cat.politecnicllevant.excursions.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** POST /logout → esborra la sessió i torna a la llista. Només POST: un GET dona 405. */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession sessio = req.getSession(false);
        if (sessio != null) {
            sessio.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/excursions");
    }
}
