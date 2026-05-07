<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.ContactMessage" %>
<%@ include file="admin-header.jsp" %>

<h2>Customer Messages</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Subject</th>
        <th>Message</th>
        <th>Date</th>
    </tr>

<%
    List<ContactMessage> messages = (List<ContactMessage>) request.getAttribute("messages");

    if (messages != null && !messages.isEmpty()) {
        for (ContactMessage m : messages) {
%>
    <tr>
        <td>#<%= m.getId() %></td>
        <td><%= m.getName() %></td>
        <td><%= m.getEmail() %></td>
        <td><%= m.getSubject() %></td>
        <td><%= m.getMessage() %></td>
        <td><%= m.getCreatedAt() %></td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="6">No contact messages found.</td>
    </tr>
<%
    }
%>
</table>

<%@ include file="admin-footer.jsp" %>