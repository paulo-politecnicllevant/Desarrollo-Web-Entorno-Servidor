package cat.politecnicllevant.forn.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** POST /logout → esborra la sessió sencera (l'usuari i també la cistella) i torna als productes. */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession sessio = req.getSession(false);     // false: no en cream una només per esborrar-la
        if (sessio != null) {
            sessio.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/productes");
    }
}
