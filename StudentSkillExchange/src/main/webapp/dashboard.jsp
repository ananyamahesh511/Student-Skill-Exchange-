<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="true"%>

<%@ page import="Model.User"%>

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
<title>SkillSwap Dashboard</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<link rel="stylesheet" href="css/style.css">

</head>

<body class="bg-light">

<jsp:include page="includes/navbar.jsp"/>

<div class="container mt-4">

    <!-- Welcome Section -->
    <div class="p-4 mb-4 bg-primary text-white rounded shadow">
        <h2>
            Welcome, <%= user.getName() %> 👋
        </h2>

        <p>
            Exchange skills, learn faster, and help others grow.
        </p>
    </div>

    <!-- Dashboard Cards -->
    <div class="row g-4">

        <div class="col-md-3">
            <div class="card shadow border-0 text-center">
                <div class="card-body">
                    <i class="fa-solid fa-users fa-3x text-primary"></i>

                    <h5 class="mt-3">Online Users</h5>

                    <h2>${onlineUsers}</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow border-0 text-center">
                <div class="card-body">
                    <i class="fa-solid fa-chalkboard-user fa-3x text-success"></i>

                    <h5 class="mt-3">Teaching</h5>

                    <h2>${teachCount}</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow border-0 text-center">
                <div class="card-body">
                    <i class="fa-solid fa-book-open fa-3x text-warning"></i>

                    <h5 class="mt-3">Learning</h5>

                    <h2>${learnCount}</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow border-0 text-center">
                <div class="card-body">
                    <i class="fa-solid fa-envelope fa-3x text-danger"></i>

                    <h5 class="mt-3">Requests</h5>

                    <h2>${pendingRequests}</h2>
                </div>
            </div>
        </div>

    </div>

    <!-- Quick Actions -->
    <div class="card shadow mt-5">
        <div class="card-body">

            <h4>Quick Actions</h4>

            <a href="addSkill.jsp"
               class="btn btn-primary m-2">
                Add Skill
            </a>

            <a href="mentors"
               class="btn btn-success m-2">
                Find Mentors
            </a>

            <a href="requests.jsp"
               class="btn btn-warning m-2">
                View Requests
            </a>

        </div>
    </div>

    <!-- Motivation Card -->
    <div class="alert alert-info mt-4 shadow">
        🌟 "Knowledge grows when shared."
    </div>

</div>

</body>
</html>