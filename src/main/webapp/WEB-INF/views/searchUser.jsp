<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.smartrack.smarttrack.model.Tech" %>

<html>
<head>
    <title>Search Technician - SmarTrack</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f2f2f2;
            margin: 0; padding: 0;
        }
        .container {
            max-width: 900px;
            margin: 50px auto;
            text-align: center;
            padding: 40px;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        }
        h2 { color: #333; font-size: 32px; margin-bottom: 20px; }
        .search-box {
            margin: 20px auto;
        }
        input[type="text"] {
            padding: 10px;
            width: 300px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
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
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 12px;
        }
        th {
            background-color: #2575fc;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Search Technician</h2>

        <form action="searchUser" method="get" class="search-box">
            <input type="text" name="techName" placeholder="Enter technician name..." required />
            <button type="submit" class="btn btn-blue">Search</button>
        </form>

        <%
            List<Tech> techs = (List<Tech>) request.getAttribute("techs");
            if (techs != null && !techs.isEmpty()) {
        %>
            <table>
                <tr>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                </tr>
                <% for (Tech tech : techs) { %>
                    <tr>
                        <td><%= tech.getTechFirstName() %></td>
                        <td><%= tech.getTechLastName() %></td>
                        <td><%= tech.getTechEmail() %></td>
                    </tr>
                <% } %>
            </table>
        <% } else if (request.getParameter("techName") != null) { %>
            <p>No technicians found.</p>
        <% } %>

        <a href="landing.jsp" class="btn btn-blue">Return to Landing</a>
    </div>
</body>
</html>
