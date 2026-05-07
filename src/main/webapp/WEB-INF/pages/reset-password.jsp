<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<h1>Reset Password</h1>

<% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
<% } %>

<form method="post" action="${pageContext.request.contextPath}/reset-password" class="form">
    <input type="hidden" name="token" value="<%= request.getAttribute("token") %>">

    <label>New Password</label>
    <input type="password" name="password" required>

    <label>Confirm Password</label>
    <input type="password" name="confirmPassword" required>

    <button class="btn" type="submit">Reset Password</button>
</form>

<%@ include file="footer.jsp" %>