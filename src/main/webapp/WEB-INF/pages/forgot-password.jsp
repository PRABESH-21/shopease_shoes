<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<h1>Forgot Password</h1>

<% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
<% } %>

<% if (request.getAttribute("success") != null) { %>
    <p class="success"><%= request.getAttribute("success") %></p>
    <p><a href="<%= request.getAttribute("resetLink") %>"><%= request.getAttribute("resetLink") %></a></p>
<% } %>

<form method="post" action="${pageContext.request.contextPath}/forgot-password" class="form">
    <label>Email</label>
    <input type="email" name="email" required>

    <button class="btn" type="submit">Generate Reset Link</button>
</form>

<%@ include file="footer.jsp" %>