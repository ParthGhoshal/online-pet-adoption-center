<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.pawsconnect.model.Application" %>
<html>
<head><title>My Applications - PawsConnect</title></head>
<body>
<%@ include file="header.jsp" %>
<%
    List<Application> apps = (List<Application>) request.getAttribute("applications");
%>
<div class="container">
    <h2>My Applications</h2>
    <% if (apps == null || apps.isEmpty()) { %>
        <p>You have not applied for any pet yet.</p>
    <% } else { %>
    <table>
        <tr><th>Pet</th><th>Your message</th><th>Status</th></tr>
        <% for (Application a : apps) { %>
        <tr>
            <td><%= a.getPetName() %></td>
            <td><%= a.getMessage() %></td>
            <td class="<%= a.getStatus().toLowerCase() %>"><%= a.getStatus() %></td>
        </tr>
        <% } %>
    </table>
    <% } %>
</div>
</body>
</html>
