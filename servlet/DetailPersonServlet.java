package servlet;

import dao.PersonDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/detail-person")
public class DetailPersonServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        PersonDAO dao = new PersonDAO();
        req.setAttribute("person", dao.getById(id));

        req.getRequestDispatcher("detail-person.jsp").forward(req, resp);
    }
}