package cat.politecnicllevant.platges.controller;

import cat.politecnicllevant.platges.model.Platja;
import cat.politecnicllevant.platges.model.PlatjaModel;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/platges")
public class PlatgesServlet extends HttpServlet {

    private PlatjaModel platjaModel;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        platjaModel = PlatjaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String municipi = req.getParameter("municipi");

        if (municipi.isBlank()){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }

        List<Platja> platges = platjaModel.platges(municipi);

        if(platges == null){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }

        req.setAttribute("platja", platges);

        req.getRequestDispatcher("/WEB-INF/platges.jsp").forward(req, resp);

    }
}
