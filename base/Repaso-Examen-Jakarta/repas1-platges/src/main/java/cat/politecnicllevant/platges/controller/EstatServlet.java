package cat.politecnicllevant.platges.controller;

import cat.politecnicllevant.platges.model.PlatjaModel;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/estat")
public class EstatServlet extends HttpServlet {

    private PlatjaModel platjaModel;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        platjaModel = PlatjaModel.instancia();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

    }
}
