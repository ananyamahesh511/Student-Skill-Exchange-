package servlet;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        UserDAO dao = new UserDAO();

        User user = dao.login(username, password);

        if (user != null) {

            HttpSession session =
                    request.getSession();

            session.setAttribute(
                    "user", user);

            if (user.getRole()
                    .equals("admin")) {

                response.sendRedirect(
                        "admin.jsp");
            } else {

                response.sendRedirect(
                        "dashboard");
            }

        } else {

            response.getWriter()
                    .println("Invalid Login!");
        }
    }
}
