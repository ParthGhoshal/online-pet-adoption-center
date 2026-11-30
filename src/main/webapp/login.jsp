<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Login - PawsConnect</title></head>
<body>
<%@ include file="header.jsp" %>
<div class="box">
    <h2>Login</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="login" method="post">
        <label>Email</label>
        <input type="email" name="email" required>
        <label>Password</label>
        <input type="password" name="password" required>
        <button type="submit">Login</button>
    </form>
    <p>New here? <a href="register">Register</a></p>
</div>
</body>
</html>
