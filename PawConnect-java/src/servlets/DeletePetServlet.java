package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import utils.DBConnection;


public class DeletePetServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");

        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM pets WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.getWriter().println("<script>alert('Pet deleted successfully!'); window.location='admin-dashboard.jsp';</script>");
            } else {
                response.getWriter().println("<script>alert('Delete failed!'); window.location='admin-dashboard.jsp';</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('Error: " + e.getMessage() + "'); window.location='admin-dashboard.jsp';</script>");
        }
    }
}
