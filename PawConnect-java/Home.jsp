<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("Login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
</head>
<body style="background-color:black; color:white;">
    <h1>Welcome, <%= username %> 🎉</h1>
    <a href="Logout.jsp" style="color:yellow;">Logout</a>
</body>
</html>
