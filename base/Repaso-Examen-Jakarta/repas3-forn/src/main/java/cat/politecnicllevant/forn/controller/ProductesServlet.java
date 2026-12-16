package cat.politecnicllevant.forn.controller;

import cat.politecnicllevant.forn.model.ProducteModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** GET /productes → la llista de productes, amb un botó per afegir-ne cada un a la cistella. */
@WebServlet("/productes")
public class ProductesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("productes", ProducteModel.instancia().productes());
        req.getRequestDispatcher("/WEB-INF/productes.jsp").forward(req, resp);
    }
}
