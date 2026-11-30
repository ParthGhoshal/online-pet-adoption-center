<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.pawsconnect.model.Pet" %>
<html>
<head><title>Pets - PawsConnect</title></head>
<body>
<%@ include file="header.jsp" %>
<%
    List<Pet> pets = (List<Pet>) request.getAttribute("pets");
    String keyword = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");
    String type = request.getParameter("type") == null ? "" : request.getParameter("type");
    String gender = request.getParameter("gender") == null ? "" : request.getParameter("gender");
    String maxAge = request.getParameter("maxAge") == null ? "" : request.getParameter("maxAge");
%>
<div class="container">
    <h2>Find your new friend</h2>

    <!-- search filters -->
    <form action="pets" method="get" class="filters">
        <input type="text" name="keyword" placeholder="Name or breed" value="<%= keyword %>">
        <select name="type">
            <option value="">All types</option>
            <option value="Dog" <%= type.equals("Dog") ? "selected" : "" %>>Dog</option>
            <option value="Cat" <%= type.equals("Cat") ? "selected" : "" %>>Cat</option>
            <option value="Rabbit" <%= type.equals("Rabbit") ? "selected" : "" %>>Rabbit</option>
            <option value="Other" <%= type.equals("Other") ? "selected" : "" %>>Other</option>
        </select>
        <select name="gender">
            <option value="">Any gender</option>
            <option value="Male" <%= gender.equals("Male") ? "selected" : "" %>>Male</option>
            <option value="Female" <%= gender.equals("Female") ? "selected" : "" %>>Female</option>
        </select>
        <input type="number" name="maxAge" placeholder="Max age" min="0" value="<%= maxAge %>">
        <button type="submit">Search</button>
        <a href="pets">Clear</a>
    </form>

    <% if (pets == null || pets.isEmpty()) { %>
        <p>No pets found.</p>
    <% } else { %>
    <div class="cards">
        <% for (Pet p : pets) { %>
        <div class="card">
            <h3><%= p.getName() %></h3>
            <p><b><%= p.getType() %></b> - <%= p.getBreed() %></p>
            <p>Age: <%= p.getAge() %> | <%= p.getGender() %></p>
            <p><%= p.getDescription() %></p>
            <p class="<%= p.isAvailable() ? "available" : "adopted" %>"><%= p.getStatus() %></p>

            <% if (p.isAvailable() && currentUser != null && !currentUser.isAdmin()) { %>
                <form action="apply" method="post">
                    <input type="hidden" name="petId" value="<%= p.getId() %>">
                    <input type="text" name="message" placeholder="Why do you want to adopt?" required>
                    <button type="submit">Apply to Adopt</button>
                </form>
            <% } else if (p.isAvailable() && currentUser == null) { %>
                <a href="login">Login to apply</a>
            <% } %>

            <% if (currentUser != null && currentUser.isAdmin()) { %>
                <form action="admin/deletePet" method="post" onsubmit="return confirm('Delete this pet?');">
                    <input type="hidden" name="id" value="<%= p.getId() %>">
                    <button type="submit" class="danger">Delete</button>
                </form>
            <% } %>
        </div>
        <% } %>
    </div>
    <% } %>
</div>
</body>
</html>
