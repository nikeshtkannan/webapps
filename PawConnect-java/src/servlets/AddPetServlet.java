package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import utils.DBConnection;

public class AddPetServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String type = request.getParameter("type");
        String contact = request.getParameter("contact_no");
        String status = request.getParameter("status");

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO pets(name, age, type, contact_no, status) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));
            ps.setString(3, type);
            ps.setString(4, contact);
            ps.setString(5, status);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.getWriter().println("<script>alert('Pet added successfully!'); window.location='admin-dashboard.jsp';</script>");
            } else {
                response.getWriter().println("<script>alert('Failed to add pet!'); window.location='admin-dashboard.jsp';</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('Error: " + e.getMessage() + "'); window.location='admin-dashboard.jsp';</script>");
        }
    }
}
