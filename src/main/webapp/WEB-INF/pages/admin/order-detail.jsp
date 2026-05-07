<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.shopease.model.*" %>
<%@ include file="admin-header.jsp" %>

<%
Order order = (Order) request.getAttribute("order");
%>

<h2>Order Detail #<%= order.getId() %></h2>

<p>User: <%= order.getCustomerName() %></p>
<p>Status: <%= order.getStatus() %></p>

<form method="post" action="${pageContext.request.contextPath}/admin">
    <input type="hidden" name="action" value="updateOrderStatus">
    <input type="hidden" name="orderId" value="<%= order.getId() %>">

    <select name="status">
        <option>pending</option>
        <option>confirmed</option>
        <option>packed</option>
        <option>shipped</option>
        <option>delivered</option>
    </select>

    <button type="submit">Update</button>
</form>

<table>
<tr>
    <th>Product</th>
    <th>Qty</th>
    <th>Price</th>
</tr>

<% for (OrderItem i : order.getItems()) { %>
<tr>
    <td><%= i.getProductName() %></td>
    <td><%= i.getQuantity() %></td>
    <td>Rs. <%= i.getPrice() %></td>
</tr>
<% } %>

</table>

<%@ include file="admin-footer.jsp" %>