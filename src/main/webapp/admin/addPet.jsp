<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Add Pet - PawsConnect</title></head>
<body>
<%@ include file="../header.jsp" %>
<div class="box">
    <h2>Add a Pet</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="addPet" method="post">
        <label>Name</label>
        <input type="text" name="name" required>
        <label>Type</label>
        <select name="type">
            <option>Dog</option>
            <option>Cat</option>
            <option>Rabbit</option>
            <option>Other</option>
        </select>
        <label>Breed</label>
        <input type="text" name="breed">
        <label>Age</label>
        <input type="number" name="age" min="0" required>
        <label>Gender</label>
        <select name="gender">
            <option>Male</option>
            <option>Female</option>
        </select>
        <label>Description</label>
        <textarea name="description" rows="3"></textarea>
        <button type="submit">Add Pet</button>
    </form>
</div>
</body>
</html>
