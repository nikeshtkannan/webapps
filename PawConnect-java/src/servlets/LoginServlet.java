package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import utils.DBConnection;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?"
            );
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // store user in session
                HttpSession session = request.getSession();
                session.setAttribute("username", rs.getString("username"));

                // success alert + redirect
                out.println("<script type=\"text/javascript\">");
                out.println("alert('Login successful!');");
                out.println("window.location.href = 'Home.jsp';");
                out.println("</script>");
            } else {
                // fail alert + stay on login
                out.println("<script type=\"text/javascript\">");
                out.println("alert('Invalid email or password.');");
                out.println("window.location.href = 'Login.jsp';");
                out.println("</script>");
            }
        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
