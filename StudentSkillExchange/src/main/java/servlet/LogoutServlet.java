package servlet;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Model.User;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session != null) {

            User user =
                (User) session.getAttribute("user");

            if (user != null) {
                UserDAO dao = new UserDAO();

                dao.updateOnlineStatus(
                        user.getUserId(),
                        false);
            }

            session.invalidate();
        }

        response.sendRedirect("login.jsp");
    }
}