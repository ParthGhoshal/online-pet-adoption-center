<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Register - PawsConnect</title></head>
<body>
<%@ include file="header.jsp" %>
<div class="box">
    <h2>Create Account</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="register" method="post">
        <label>Name</label>
        <input type="text" name="name" required>
        <label>Email</label>
        <input type="email" name="email" required>
        <label>Password</label>
        <input type="password" name="password" required>
        <button type="submit">Register</button>
    </form>
    <p>Already have an account? <a href="login">Login</a></p>
</div>
</body>
</html>
