<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.smartrack.smarttrack.model.Tech" %>

<%
    String role = (String) session.getAttribute("userRole");
    Tech tech = (Tech) session.getAttribute("user");

    if (!"tech".equals(role) || tech == null) {
        response.sendRedirect("landing.jsp");
        return;
    }
%>

<html>
<head>
    <title>Create New Log - SmarTrack</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f2f2f2;
            margin: 0;
            padding: 0;
        }

        .form-container {
            max-width: 500px;
            margin: 60px auto; /* margen arriba y abajo más notable */
            padding: 40px;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
            text-align: center;
        }

        h2 {
            color: #333;
            margin-bottom: 30px;
            font-size: 28px;
        }

        label {
            display: block;
            text-align: left;
            margin-bottom: 5px;
            color: #555;
            font-weight: bold;
        }

        input[type="text"], textarea {
            width: 100%;
            padding: 12px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 14px;
            box-sizing: border-box;
        }

        textarea { resize: vertical; min-height: 80px; }

        .btn {
            display: inline-block;
            margin: 10px 0;
            padding: 12px 25px;
            border: none;
            border-radius: 8px;
            font-weight: bold;
            cursor: pointer;
            text-decoration: none;
            transition: 0.3s;
        }

        .btn-submit { background-color: #2575fc; color: #fff; }
        .btn-submit:hover { background-color: #1051c1; }

        .btn-return { background-color: #00bfff; color: #fff; }
        .btn-return:hover { background-color: #0095dd; }

        .message {
            font-size: 14px;
            margin-top: 15px;
            font-weight: bold;
        }

        .error { color: red; }
        .success { color: green; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Create New Log</h2>

        <form action="${pageContext.request.contextPath}/createLog" method="post">
            <label>Project Name:</label>
            <input type="text" name="project_name" required>

            <label>Site Name:</label>
            <input type="text" name="site_name" required>

            <label>Log Content:</label>
            <textarea name="log_content" required></textarea>

            <input type="submit" value="Submit Log" class="btn btn-submit">
        </form>


  <a href="${pageContext.request.contextPath}/landing" class="btn btn-logout">Return to Landing</a>
        <!-- Mensajes de éxito o error -->
        <div class="message error">
            ${errorMessage != null ? errorMessage : ""}
        </div>
        <div class="message success">
            ${successMessage != null ? successMessage : ""}
        </div>
    </div>
</body>
</html>
