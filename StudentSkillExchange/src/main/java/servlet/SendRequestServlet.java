package servlet;

import java.io.IOException;

import dao.RequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Model.User;

@WebServlet("/sendRequest")
public class SendRequestServlet
        extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        HttpSession session =
                request.getSession(false);

        User user =
                (User) session.getAttribute(
                        "user");

        int mentorId =
                Integer.parseInt(
                        request.getParameter(
                                "mentorId"));

        int skillId =
                Integer.parseInt(
                        request.getParameter(
                                "skillId"));

        RequestDAO dao =
                new RequestDAO();

        boolean status =
                dao.sendRequest(
                        user.getUserId(),
                        mentorId,
                        skillId);

        if (status) {
            response.sendRedirect(
                    "requests.jsp");
        } else {
            response.getWriter()
                    .println(
                            "Request failed!");
        }
    }
}