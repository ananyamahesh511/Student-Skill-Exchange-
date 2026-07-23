package servlet;

import java.io.IOException;

import dao.SkillDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Model.User;

@WebServlet("/addSkill")
public class AddSkillServlet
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

        int skillId =
                Integer.parseInt(
                        request.getParameter(
                                "skillId"));

        String type =
                request.getParameter(
                        "type");

        SkillDAO dao =
                new SkillDAO();

        boolean status =
                dao.addSkill(
                        user.getUserId(),
                        skillId,
                        type);

        if (status) {
            response.sendRedirect(
                    "dashboard");
        } else {
            response.getWriter()
                    .println(
                            "Unable to add skill");
        }
    }
}