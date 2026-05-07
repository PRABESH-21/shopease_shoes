<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.shopease.model.User" %>
<%@ include file="header.jsp" %>

<%
    User profileUser = (User) request.getAttribute("user");
%>

<h1>My Profile</h1>

<% if (request.getAttribute("success") != null) { %>
    <p class="success"><%= request.getAttribute("success") %></p>
<% } %>

<% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
<% } %>

<form method="post" action="${pageContext.request.contextPath}/profile" class="form">
    <label>Full Name</label>
    <input type="text" name="fullName" value="<%= profileUser.getFullName() %>" required>

    <label>Email</label>
    <input type="email" value="<%= profileUser.getEmail() %>" readonly>

    <label>Phone</label>
    <input type="text" name="phone" value="<%= profileUser.getPhone() %>" required>

    <label>Address</label>
    <textarea name="address"><%= profileUser.getAddress() == null ? "" : profileUser.getAddress() %></textarea>

    <button class="btn" type="submit">Update Profile</button>
</form>

<%@ include file="footer.jsp" %>