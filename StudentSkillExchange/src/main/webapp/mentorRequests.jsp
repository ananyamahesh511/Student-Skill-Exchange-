<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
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

ResultSet rs =
        dao.getRequestsForMentor(
                user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>

<title>Mentor Requests</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

</head>

<body>

<jsp:include page="includes/navbar.jsp"/>

<div class="container mt-4">

<h2>Requests Received</h2>

<table class="table table-bordered">

<tr>
    <th>Learner</th>
    <th>Skill</th>
    <th>Status</th>
    <th>Action</th>
</tr>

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

<td>

<%
if(rs.getString("status")
        .equals("requested")){
%>

<form action="updateRequest"
      method="post"
      style="display:inline;">

    <input type="hidden"
           name="requestId"
           value="<%= rs.getInt("request_id") %>">

    <input type="hidden"
           name="status"
           value="accepted">

    <button class="btn btn-success">
        Accept
    </button>

</form>

<form action="updateRequest"
      method="post"
      style="display:inline;">

    <input type="hidden"
           name="requestId"
           value="<%= rs.getInt("request_id") %>">

    <input type="hidden"
           name="status"
           value="rejected">

    <button class="btn btn-danger">
        Reject
    </button>

</form>

<%
} else {
%>

<span class="badge bg-info">
    <%= rs.getString("status") %>
</span>

<%
}
%>

</td>

</tr>

<%
}
%>

</table>

</div>

</body>
</html>