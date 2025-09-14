<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>User Registration - SmarTrack</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f2f2f2;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .form-container {
            background-color: #ffffff;
            padding: 30px 35px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
            width: 320px;
            text-align: center;
        }

        h2 {
            color: #333;
            margin-bottom: 25px;
            font-size: 24px;
        }

        label {
            display: block;
            text-align: left;
            margin-bottom: 5px;
            color: #555;
            font-weight: bold;
            font-size: 14px;
        }

        input[type="text"], input[type="email"], input[type="password"], select {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 14px;
            box-sizing: border-box;
        }

        select {
            cursor: pointer;
        }

        input[type="submit"], .btn-return {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 8px;
            font-size: 15px;
            font-weight: bold;
            cursor: pointer;
            transition: 0.3s;
            margin-bottom: 10px;
            text-decoration: none;
            display: inline-block;
            text-align: center;
        }

        input[type="submit"] {
            background-color: #2575fc; /* azul oscuro */
            color: #fff;
        }

        input[type="submit"]:hover {
            background-color: #1051c1;
        }

        .btn-return {
            background-color: #00bfff; /* azul claro */
            color: #fff;
        }

        .btn-return:hover {
            background-color: #0095dd;
        }

        .message {
            font-size: 13px;
            margin-top: 8px;
        }

        .error {
            color: red;
        }

        .success {
            color: green;
        }

        @media (max-width: 350px) {
            .form-container {
                width: 90%;
                padding: 25px 20px;
            }
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Register a New User</h2>

        <form action="${pageContext.request.contextPath}/registerUser" method="post">
            <label>First Name:</label>
            <input type="text" name="firstName" required>

            <label>Last Name:</label>
            <input type="text" name="lastName" required>

            <label>Email:</label>
            <input type="email" name="email" required>

            <label>Password:</label>
            <input type="password" name="password" required>

            <label>Role:</label>
            <select name="role" required>
                <option value="manager">Manager</option>
                <option value="tech">Technician</option>
            </select>

            <input type="submit" value="Register User">
        </form>

        <!-- Botón para regresar a landing.jsp -->
          <a href="${pageContext.request.contextPath}/landing" class="btn btn-logout">Return to Landing</a>

        <div class="message error">
            ${errorMessage != null ? errorMessage : ""}
        </div>
        <div class="message success">
            ${successMessage != null ? successMessage : ""}
        </div>
    </div>
</body>
</html>
