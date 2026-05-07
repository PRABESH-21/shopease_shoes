<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.shopease.model.*" %>
<%@ include file="header.jsp" %>

<%
    Order order = (Order) request.getAttribute("order");
%>

<h1>Order #<%= order.getId() %></h1>

<p>Status: <strong><%= order.getStatus() %></strong></p>
<p>Payment: <%= order.getPaymentMethod() %></p>
<p>Shipping Address: <%= order.getShippingAddress() %></p>

<table>
    <tr>
        <th>Product</th>
        <th>Size</th>
        <th>Qty</th>
        <th>Price</th>
        <th>Total</th>
    </tr>

<% for (OrderItem item : order.getItems()) { %>
    <tr>
        <td><%= item.getProductName() %></td>
        <td><%= item.getShoeSize() %></td>
        <td><%= item.getQuantity() %></td>
        <td>Rs. <%= item.getPrice() %></td>
        <td>Rs. <%= item.getSubtotal() %></td>
    </tr>
<% } %>
</table>

<h2>Total: Rs. <%= order.getTotalAmount() %></h2>

<%@ include file="footer.jsp" %>