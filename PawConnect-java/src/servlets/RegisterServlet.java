package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utils.DBConnection;

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try (Connection con = DBConnection.getConnection()) {
            // Insert query
            String query = "INSERT INTO users(username, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            int rows = ps.executeUpdate();

           if (rows > 0) {
            // Success
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Registration successful! Please login.');");
            out.println("window.location.href = 'Login.jsp';");
            out.println("</script>");
            } else {
                    // Failed
                    out.println("<script type=\"text/javascript\">");
                    out.println("alert('Registration failed. Please try again.');");
                    out.println("window.location.href = 'Register.jsp';");
                    out.println("</script>");
}

        } catch (ClassNotFoundException e) {
            out.println("<h1>Error: JDBC Driver not found!</h1>");
            e.printStackTrace(out);
        } catch (SQLException e) {
            out.println("<h1>Database Error!</h1>");
            e.printStackTrace(out);
        }
    }
}
