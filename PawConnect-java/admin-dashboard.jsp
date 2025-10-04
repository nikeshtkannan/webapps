<%@ page import="java.sql.*" %>
<%@ page import="utils.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>
    <h2>Add New Pet</h2>
    <form action="addPet" method="post">
        <label>Name:</label><br>
        <input type="text" name="name" required><br>

        <label>Age:</label><br>
        <input type="number" name="age" required><br>

        <label>Type/Breed:</label><br>
        <input type="text" name="type"><br>

        <label>Contact No:</label><br>
        <input type="text" name="contact_no" required><br>

        <label>Status:</label><br>
        <select name="status">
            <option value="Available">Available</option>
            <option value="Adopted">Adopted</option>
        </select><br><br>

        <button type="submit">Add Pet</button>
    </form>

    <hr>
    <h2>Manage Pets</h2>
    <table border="1" cellpadding="10">
        <tr>
            <th>Name</th>
            <th>Age</th>
            <th>Type</th>
            <th>Contact</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
        <%
            try (Connection con = DBConnection.getConnection()) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM pets");
                while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getString("name") %></td>
            <td><%= rs.getInt("age") %></td>
            <td><%= rs.getString("type") %></td>
            <td><%= rs.getString("contact_no") %></td>
            <td><%= rs.getString("status") %></td>
            <td>
                <a href="edit-pet.jsp?id=<%= rs.getInt("id") %>">Edit</a> |
                <a href="deletePet?id=<%= rs.getInt("id") %>">Delete</a>
            </td>
        </tr>
        <%
                }
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }
        %>
    </table>
</body>
</html>
