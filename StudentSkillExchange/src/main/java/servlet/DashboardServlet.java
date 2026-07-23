package servlet;

import java.io.IOException;

import dao.DashboardDAO;
import dao.SkillDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Model.User;

@WebServlet("/dashboard")
public class DashboardServlet
        extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null) {
            response.sendRedirect(
                    "login.jsp");
            return;
        }

        User user =
                (User) session.getAttribute(
                        "user");

        SkillDAO skillDAO =
                new SkillDAO();

        DashboardDAO dashboardDAO =
                new DashboardDAO();

        request.setAttribute(
                "onlineUsers",
                dashboardDAO.getOnlineUsers());

        request.setAttribute(
                "teachCount",
                skillDAO.getTeachingCount(
                        user.getUserId()));

        request.setAttribute(
                "learnCount",
                skillDAO.getLearningCount(
                        user.getUserId()));

        request.setAttribute(
                "pendingRequests",
                dashboardDAO.getPendingRequests(
                        user.getUserId()));

        request.getRequestDispatcher(
                "dashboard.jsp")
                .forward(request,
                        response);
    }
}