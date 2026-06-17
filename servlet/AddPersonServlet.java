package servlet;

import dao.PersonDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.*;

import java.io.IOException;

@WebServlet("/add-person")
public class AddPersonServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String type = req.getParameter("type");

        Person p;

        switch (type) {
            case "STUDENT" -> p = new Student();
            case "LECTURER" -> p = new Lecturer();
            default -> p = new Staff();
        }

        p.setFirstName(req.getParameter("firstName"));
        p.setLastName(req.getParameter("lastName"));
        p.setBirthYear(Integer.parseInt(req.getParameter("birthYear")));

        new PersonDAO().save(p);

        resp.sendRedirect("list-person");
    }
}