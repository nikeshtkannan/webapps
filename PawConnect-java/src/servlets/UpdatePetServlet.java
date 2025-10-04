package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import utils.DBConnection;

public class UpdatePetServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String type = request.getParameter("type");
        String contact_no = request.getParameter("contact_no");
        String status = request.getParameter("status");

        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE pets SET name=?, age=?, type=?, contact_no=?, status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));
            ps.setString(3, type);
            ps.setString(4, contact_no);
            ps.setString(5, status);
            ps.setInt(6, Integer.parseInt(id));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.getWriter().println("<script>alert('Pet updated successfully!'); window.location='admin-dashboard.jsp';</script>");
            } else {
                response.getWriter().println("<script>alert('Update failed!'); window.location='admin-dashboard.jsp';</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('Error: " + e.getMessage() + "'); window.location='admin-dashboard.jsp';</script>");
        }
    }
}
