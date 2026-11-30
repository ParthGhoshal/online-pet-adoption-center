<%@ page import="com.pawsconnect.model.User" %>
<%
    User currentUser = (User) session.getAttribute("user");
%>
<link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
<div class="navbar">
    <span class="logo">PawsConnect</span>
    <div>
        <a href="<%= request.getContextPath() %>/pets">Pets</a>
        <% if (currentUser == null) { %>
            <a href="<%= request.getContextPath() %>/login">Login</a>
            <a href="<%= request.getContextPath() %>/register">Register</a>
        <% } else { %>
            <% if (currentUser.isAdmin()) { %>
                <a href="<%= request.getContextPath() %>/admin/addPet">Add Pet</a>
                <a href="<%= request.getContextPath() %>/admin/applications">Applications</a>
            <% } else { %>
                <a href="<%= request.getContextPath() %>/myApplications">My Applications</a>
            <% } %>
            <a href="<%= request.getContextPath() %>/logout">Logout (<%= currentUser.getName() %>)</a>
        <% } %>
    </div>
</div>
