<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.pawsconnect.model.Application" %>
<html>
<head><title>Applications - PawsConnect</title></head>
<body>
<%@ include file="../header.jsp" %>
<%
    List<Application> apps = (List<Application>) request.getAttribute("applications");
%>
<div class="container">
    <h2>All Adoption Applications</h2>
    <% if (apps == null || apps.isEmpty()) { %>
        <p>No applications yet.</p>
    <% } else { %>
    <table>
        <tr><th>User</th><th>Pet</th><th>Message</th><th>Status</th><th>Action</th></tr>
        <% for (Application a : apps) { %>
        <tr>
            <td><%= a.getUserName() %></td>
            <td><%= a.getPetName() %></td>
            <td><%= a.getMessage() %></td>
            <td class="<%= a.getStatus().toLowerCase() %>"><%= a.getStatus() %></td>
            <td>
                <% if ("Pending".equals(a.getStatus())) { %>
                <form action="applications" method="post" style="display:inline">
                    <input type="hidden" name="id" value="<%= a.getId() %>">
                    <button type="submit" name="status" value="Approved">Approve</button>
                    <button type="submit" name="status" value="Rejected" class="danger">Reject</button>
                </form>
                <% } else { %> - <% } %>
            </td>
        </tr>
        <% } %>
    </table>
    <% } %>
</div>
</body>
</html>
