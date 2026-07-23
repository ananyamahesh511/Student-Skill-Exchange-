<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="true"%>

<%@ page import="Model.User" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Skill</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<jsp:include page="includes/navbar.jsp"/>

<div class="container mt-4">

    <div class="card shadow p-4">

        <h2 class="mb-4">Add Skill</h2>

        <form action="addSkill" method="post">

            <div class="mb-3">
                <label class="form-label">
                    Select Skill
                </label>

                <select name="skillId"
                        class="form-select"
                        required>

                    <option value="">-- Select Skill --</option>

                    <option value="1">Java</option>
                    <option value="2">Python</option>
                    <option value="3">C Programming</option>
                    <option value="4">Web Development</option>
                    <option value="5">DBMS</option>
                    <option value="6">Machine Learning</option>
                    <option value="7">UI/UX</option>
                    <option value="8">Data Structures</option>

                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">
                    Type
                </label>

                <select name="type"
                        class="form-select"
                        required>

                    <option value="teach">
                        Teach
                    </option>

                    <option value="learn">
                        Learn
                    </option>

                </select>
            </div>

            <button type="submit"
                    class="btn btn-primary">
                Add Skill
            </button>

        </form>

    </div>

</div>

</body>
</html>