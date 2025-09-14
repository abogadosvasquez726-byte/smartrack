<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.smartrack.smarttrack.model.Log" %>

<html>
<head>
    <title>Search Log - SmarTrack</title>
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
        <h2>Search Log</h2>

        <form action="searchLog" method="get" class="search-box">
            <input type="text" name="projectName" placeholder="Enter project name..." required />
            <button type="submit" class="btn btn-blue">Search</button>
        </form>

        <%
            List<Log> logs = (List<Log>) request.getAttribute("logs");
            if (logs != null && !logs.isEmpty()) {
        %>
            <table>
                <tr>
                    <th>Log ID</th>
                    <th>Technician ID</th>
                    <th>Project Name</th>
                    <th>Site Name</th>
                    <th>Log Content</th>
                    <th>Timestamp</th>
                </tr>
                <% for (Log log : logs) { %>
                    <tr>
                        <td><%= log.getLogId() %></td>
                        <td><%= log.getTechId() %></td>
                        <td><%= log.getProjectName() %></td>
                        <td><%= log.getSiteName() %></td>
                        <td><%= log.getLogContent() %></td>
                        <td><%= log.getLogTimestamp() %></td>
                    </tr>
                <% } %>
            </table>
        <% } else if (request.getParameter("projectName") != null) { %>
            <p>No logs found.</p>
        <% } %>

        <a href="landing.jsp" class="btn btn-blue">Return to Landing</a>
    </div>
</body>
</html>

