<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<title>Mentors</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

</head>

<body>

<jsp:include page="includes/navbar.jsp"/>

<div class="container mt-4">

<h2>Available Mentors</h2>

<table class="table table-bordered">

<tr>
<th>Name</th>
<th>Action</th>
</tr>

<%
Connection con =
        DBConnection.getConnection();

String sql =
"SELECT DISTINCT u.user_id,u.name " +
"FROM users u " +
"JOIN user_skills us " +
"ON u.user_id=us.user_id " +
"WHERE us.type='teach'";

PreparedStatement ps =
        con.prepareStatement(sql);

ResultSet rs =
        ps.executeQuery();

while(rs.next()){
%>

<tr>

<td>
<%= rs.getString("name") %>
</td>

<td>

<form action="sendRequest"
method="post">

<input type="hidden"
name="mentorId"
value="<%= rs.getInt("user_id") %>">

<input type="hidden"
name="skillId"
value="1">

<button class="btn btn-primary">
Send Request
</button>

</form>

</td>

</tr>

<%
}
con.close();
%>

</table>

</div>

</body>
</html>