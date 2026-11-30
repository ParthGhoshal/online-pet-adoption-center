<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<html>
<head><title>Error - PawsConnect</title></head>
<body>
<%@ include file="header.jsp" %>
<div class="box">
    <h2>Oops, something went wrong</h2>
    <p>Please go back and try again.</p>
    <a href="<%= request.getContextPath() %>/pets">Back to pets</a>
</div>
</body>
</html>
