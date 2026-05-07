<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Cart" %>
<%@ include file="header.jsp" %>

<section class="cart-page">

    <div class="cart-title">
        <h1>Your Cart</h1>
        <p>Review your selected sneakers before checkout.</p>
    </div>

<%
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    Double cartTotal = (Double) request.getAttribute("cartTotal");
%>

<% if (cartItems == null || cartItems.isEmpty()) { %>

    <div class="empty-state">
        <h2>Your cart is empty</h2>
        <p>Looks like you haven’t added any shoes yet.</p>
        <a class="btn" href="${pageContext.request.contextPath}/products">Shop Shoes</a>
    </div>

<% } else { %>

    <div class="cart-wrapper">
        <table class="cart-table">
            <tr>
                <th>Product</th>
                <th>Size</th>
                <th>Price</th>
                <th>Qty</th>
                <th>Total</th>
                <th>Action</th>
            </tr>

        <% for (Cart c : cartItems) { %>
            <tr>
                <td>
                    <div class="cart-product">
                        <img 
                            src="${pageContext.request.contextPath}/images/products/<%= c.getProductImage() %>" 
                            alt="<%= c.getProductName() %>"
                        >
                        <div>
                            <strong><%= c.getProductName() %></strong>
                            <span>Premium Sneaker</span>
                        </div>
                    </div>
                </td>

                <td>
                    <span class="size-pill"><%= c.getShoeSize() %></span>
                </td>

                <td>Rs. <%= c.getUnitPrice() %></td>

                <td>
                    <form method="post" action="${pageContext.request.contextPath}/cart" class="cart-qty-form">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="cartId" value="<%= c.getId() %>">
                        <input type="number" name="quantity" value="<%= c.getQuantity() %>" min="1">
                        <button type="submit">Update</button>
                    </form>
                </td>

                <td>
                    <strong>Rs. <%= c.getSubtotal() %></strong>
                </td>

                <td>
                    <form method="post" action="${pageContext.request.contextPath}/cart">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="cartId" value="<%= c.getId() %>">
                        <button class="remove-btn" type="submit">Remove</button>
                    </form>
                </td>
            </tr>
        <% } %>

        </table>

        <div class="cart-summary">
            <h2>Order Summary</h2>

            <div class="summary-row">
                <span>Subtotal</span>
                <strong>Rs. <%= cartTotal %></strong>
            </div>

            <div class="summary-row">
                <span>Delivery</span>
                <strong>Free</strong>
            </div>

            <div class="summary-total">
                <span>Total</span>
                <strong>Rs. <%= cartTotal %></strong>
            </div>

            <a class="btn checkout-btn" href="${pageContext.request.contextPath}/checkout">Proceed to Checkout</a>
            <a class="continue-link" href="${pageContext.request.contextPath}/products">Continue Shopping</a>
        </div>
    </div>

<% } %>

</section>

<%@ include file="footer.jsp" %>