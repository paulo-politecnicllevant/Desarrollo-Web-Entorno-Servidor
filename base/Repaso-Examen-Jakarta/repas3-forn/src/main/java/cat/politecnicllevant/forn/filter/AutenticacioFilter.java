package cat.politecnicllevant.forn.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Tot el que és sota /comanda/ només és per a qui ha entrat. Els Servlets de /comanda/ ja no ho han de mirar.
 * /productes, /afegeix, /cistella, /login i /logout queden fora: comprar no demana entrar, confirmar sí.
 */
@WebFilter("/comanda/*")
public class AutenticacioFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpSession sessio = req.getSession(false);     // false: només volem mirar, no crear-ne cap

        if (sessio == null || sessio.getAttribute("usuari") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;                                     // sense chain.doFilter: la petició no arriba al Servlet
        }
        chain.doFilter(req, resp);                      // ha entrat: la petició continua cap al Servlet
    }
}
