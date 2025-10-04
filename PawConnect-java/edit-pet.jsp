<%@ page import="java.sql.*" %>
<%@ page import="utils.DBConnection" %>
<%
    String id = request.getParameter("id");
    String name="", type="", contact="", status="";
    int age=0;

    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM pets WHERE id=?");
        ps.setInt(1, Integer.parseInt(id));
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            name = rs.getString("name");
            age = rs.getInt("age");
            type = rs.getString("type");
            contact = rs.getString("contact_no");
            status = rs.getString("status");
        }
    } catch (Exception e) {
        out.println("Error: " + e.getMessage());
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Pet</title>
</head>
<body>
    <h2>Edit Pet</h2>
    <form action="updatePet" method="post">
        <input type="hidden" name="id" value="<%= id %>">

        <label>Name:</label><br>
        <input type="text" name="name" value="<%= name %>" required><br>

        <label>Age:</label><br>
        <input type="number" name="age" value="<%= age %>" required><br>

        <label>Type/Breed:</label><br>
        <input type="text" name="type" value="<%= type %>"><br>

        <label>Contact No:</label><br>
        <input type="text" name="contact_no" value="<%= contact %>" required><br>

        <label>Status:</label><br>
        <select name="status">
            <option value="Available" <%= status.equals("Available") ? "selected" : "" %>>Available</option>
            <option value="Adopted" <%= status.equals("Adopted") ? "selected" : "" %>>Adopted</option>
        </select><br><br>

        <button type="submit">Update Pet</button>
    </form>
</body>
</html>
