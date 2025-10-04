<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <link href="https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="Register.css">

</head>
<body>
    <div class="main">
        <form action="RegisterServlet" method="post">
            <h1>Register</h1>

            <div class="input-box">
                <input type="text" name="username" placeholder="Username" required >
                <i class='bx bxs-user' style="color: rgb(103, 48, 2);"></i>
            </div>

            <div class="input-box">
                <input type="email" name="email" placeholder="Email" required>
                <i class='bx bxs-envelope' style="color: rgb(103, 48, 2);"></i>
            </div>

            <div class="input-box">
                <input type="password" name="password" placeholder="Password" required>
                <i class='bx bxs-lock-alt' style="color: rgb(103, 48, 2);"></i>
            </div>

            <!--<div class="input-box">
                <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
                <i class='bx bxs-lock-alt' style="color: rgb(103, 48, 2);"></i>
            </div>-->

            <button type="submit" class="btn">Register</button>

            <div class="login">
                <p>Already have an account?
                   <a href="Login.jsp">Login</a>
                </p>
            </div>
        </form>
    </div>

   
</body>
</html>
