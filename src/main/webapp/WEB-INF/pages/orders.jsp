<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Order" %>
<%@ include file="header.jsp" %>

<h1>My Orders</h1>

<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<table>
    <tr>
        <th>Order ID</th>
        <th>Total</th>
        <th>Status</th>
        <th>Payment</th>
        <th>Date</th>
        <th>Action</th>
    </tr>

<%
    if (orders != null) {
        for (Order o : orders) {
%>
    <tr>
        <td>#<%= o.getId() %></td>
        <td>Rs. <%= o.getTotalAmount() %></td>
        <td><%= o.getStatus() %></td>
        <td><%= o.getPaymentMethod() %></td>
        <td><%= o.getCreatedAt() %></td>
        <td><a href="${pageContext.request.contextPath}/orders?id=<%= o.getId() %>">View</a></td>
    </tr>
<%
        }
    }
%>
</table>

<%@ include file="footer.jsp" %>