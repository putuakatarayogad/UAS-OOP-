package servlet;

import dao.PersonDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/list-person")
public class ListPersonServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("persons", new PersonDAO().getAll());
        req.getRequestDispatcher("list-person.jsp").forward(req, resp);
    }
}