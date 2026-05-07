<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.User" %>
<%@ include file="admin-header.jsp" %>

<h2>All Users</h2>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Role</th>
</tr>

<%
List<User> users = (List<User>) request.getAttribute("users");
for (User u : users) {
%>
<tr>
    <td><%= u.getId() %></td>
    <td><%= u.getFullName() %></td>
    <td><%= u.getEmail() %></td>
    <td><%= u.getRole() %></td>
</tr>
<% } %>

</table>

<%@ include file="admin-footer.jsp" %>