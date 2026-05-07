<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Cart" %>
<%@ include file="header.jsp" %>

<h1>Checkout</h1>

<% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
<% } %>

<form method="post" action="${pageContext.request.contextPath}/checkout" class="form">
    <label>Shipping Address</label>
    <textarea name="shippingAddress" required></textarea>

    <label>Payment Method</label>
    <select name="paymentMethod">
        <option value="COD">Cash on Delivery</option>
        <option value="Esewa">Esewa</option>
        <option value="Khalti">Khalti</option>
        <option value="Card">Card</option>
    </select>

    <h2>Total: Rs. <%= request.getAttribute("cartTotal") %></h2>

    <button class="btn" type="submit">Place Order</button>
</form>

<%@ include file="footer.jsp" %>