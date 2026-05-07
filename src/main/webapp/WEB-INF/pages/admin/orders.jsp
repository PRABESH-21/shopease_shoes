<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Order" %>
<%@ include file="admin-header.jsp" %>

<h2>All Orders</h2>

<table>
<tr>
    <th>ID</th>
    <th>User</th>
    <th>Total</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");
for (Order o : orders) {
%>
<tr>
    <td>#<%= o.getId() %></td>
    <td><%= o.getCustomerName() %></td>
    <td>Rs. <%= o.getTotalAmount() %></td>
    <td><%= o.getStatus() %></td>
    <td>
        <a href="${pageContext.request.contextPath}/admin?action=orderDetail&id=<%= o.getId() %>">View</a>
    </td>
</tr>
<% } %>

</table>

<%@ include file="admin-footer.jsp" %>