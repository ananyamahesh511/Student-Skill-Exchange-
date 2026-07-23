<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="java.sql.*" %>
<%@ page import="Model.User" %>
<%@ page import="dao.RequestDAO" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

RequestDAO dao = new RequestDAO();
ResultSet rs = dao.getRequestsByLearner(
        user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Requests</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

<jsp:include page="includes/navbar.jsp"/>

<div class="container mt-4">

    <h2>My Skill Requests</h2>

    <table class="table table-bordered table-striped">

        <thead class="table-dark">
            <tr>
                <th>Mentor</th>
                <th>Skill</th>
                <th>Status</th>
            </tr>
        </thead>

        <tbody>

        <%
        while(rs.next()){
        %>

        <tr>

            <td>
                <%= rs.getString("name") %>
            </td>

            <td>
                <%= rs.getString("skill_name") %>
            </td>

            <td>
                <%= rs.getString("status") %>
            </td>

        </tr>

        <%
        }
        %>

        </tbody>

    </table>

</div>

</body>
</html>