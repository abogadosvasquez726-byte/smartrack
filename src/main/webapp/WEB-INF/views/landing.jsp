<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.smartrack.smarttrack.model.Manager,com.smartrack.smarttrack.model.Tech" %>

<%
    String role = (String) session.getAttribute("userRole");
%>

<html>
<head>
    <title>Landing Page - SmarTrack</title>
    <style>
        /* General */
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f2f2f2; /* gris claro */
            margin: 0;
            padding: 0;
        }

        /* Container central */
        .container {
            max-width: 900px;
            margin: 50px auto;
            text-align: center;
            padding: 40px;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        }

        h2 { color: #333; font-size: 36px; margin-bottom: 20px; }
        p { font-size: 20px; margin-bottom: 30px; color: #555; }

        /* Botones */
        .btn {
            display: inline-block;
            margin: 10px;
            padding: 12px 25px;
            border: none;
            border-radius: 8px;
            font-weight: bold;
            cursor: pointer;
            text-decoration: none;
            transition: 0.3s;
        }

        .btn-blue { background-color: #2575fc; color: #fff; }
        .btn-blue:hover { background-color: #1051c1; }

        .btn-logout { background-color: #00bfff; color: #fff; }
        .btn-logout:hover { background-color: #0095dd; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Welcome to SmarTrack</h2>

        <% if ("manager".equals(role)) { %>
            <p>Hello Manager, you can manage users and view logs.</p>
            <a href="searchUser.jsp" class="btn btn-blue">Search User</a>
            <a href="searchLog.jsp" class="btn btn-blue">Search Logs</a>
             <a href="${pageContext.request.contextPath}/registration" class="btn btn-logout">Add User</a>
            <!-- Logout via Spring controller -->
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>

        <% } else if ("tech".equals(role)) { %>
            <p>Hello Technician, you can create and view logs.</p>
            <a href="${pageContext.request.contextPath}/newLog" class="btn btn-blue">Create New Log</a>
            <a href="logHistory.jsp" class="btn btn-blue">View Log History</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>

        <% } else { %>
            <p>You are not logged in. <a href="login.jsp" class="btn btn-blue">Login</a></p>
        <% } %>
    </div>
</body>
</html>


