<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
    <link href="https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="Login.css">
</head>
<body>
    <div class="main">
        <form action="LoginServlet" method="post">
            <h1>Login</h1>

            <div class="input-box">
                <input type="email" name="email" placeholder="Email" required>
                <i class='bx bxs-user' style="color:  rgb(221, 106, 11);"></i>
            </div>

            <div class="input-box">
                <input type="password" name="password" placeholder="Password" required>
                <i class='bx bxs-lock-alt' style="color:  rgb(221, 106, 11);"></i>
            </div>

            <div class="forgot">
                <label>
                    <input type="checkbox" name="rememberMe"> &nbsp; Remember me
                </label>
                <a href="Forgot.jsp" class="forgot-password">Forgot Password?</a>
            </div>

            <button type="submit" class="btn">Login</button>

            <div class="register">
                <p>Don't have an account? <a href="Register.jsp">Register</a></p>
            </div>
        </form>
    </div>
</body>
</html>
