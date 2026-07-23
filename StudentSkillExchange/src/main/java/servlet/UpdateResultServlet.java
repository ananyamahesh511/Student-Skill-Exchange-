package servlet;

import java.io.IOException;

import dao.RequestDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateRequest")
public class UpdateResultServlet
        extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int requestId =
                Integer.parseInt(
                        request.getParameter(
                                "requestId"));

        String status =
                request.getParameter(
                        "status");

        RequestDAO dao =
                new RequestDAO();

        dao.updateStatus(
                requestId,
                status);

        response.sendRedirect(
                "requests.jsp");
    }
}