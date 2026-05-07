<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.*" %>
<%@ include file="header.jsp" %>

<%
    Product product = (Product) request.getAttribute("product");
    List<ProductSize> sizes = (List<ProductSize>) request.getAttribute("sizes");
    List<Review> reviews = (List<Review>) request.getAttribute("reviews");
    Double averageRating = (Double) request.getAttribute("averageRating");
    Integer reviewCount = (Integer) request.getAttribute("reviewCount");
    User loggedUser = (User) session.getAttribute("user");
%>

<div class="product-detail">
    <div>
        <img class="detail-img"
             src="${pageContext.request.contextPath}/images/products/<%= product.getMainImage() %>"
             alt="<%= product.getName() %>">
    </div>

    <div>
        <h1><%= product.getName() %></h1>
        <p><%= product.getDescription() %></p>

        <p>Brand: <strong><%= product.getBrandName() %></strong></p>
        <p>Gender: <%= product.getGender() == null ? "Unisex" : product.getGender() %></p>
        <p>Type: <%= product.getShoeType() %></p>
        <p>Color: <%= product.getColor() == null ? "Multiple" : product.getColor() %></p>

        <p>
            Rating:
            <strong>
                <%= averageRating == null ? "0.0" : String.format("%.1f", averageRating) %>/5
            </strong>
            (<%= reviewCount == null ? 0 : reviewCount %> reviews)
        </p>

        <h2>
            <% if (product.hasDiscount()) { %>
                <span class="old-price">Rs. <%= product.getPrice() %></span>
                Rs. <%= product.getDiscountPrice() %>
            <% } else { %>
                Rs. <%= product.getPrice() %>
            <% } %>
        </h2>

        <form method="post" action="${pageContext.request.contextPath}/cart">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="<%= product.getId() %>">

            <label>Choose Size</label>
            <select name="sizeId" required>
                <%
                    if (sizes != null && !sizes.isEmpty()) {
                        for (ProductSize s : sizes) {
                %>
                    <option value="<%= s.getId() %>" <%= s.getStock() <= 0 ? "disabled" : "" %>>
                        Size <%= s.getShoeSize() %> - Stock: <%= s.getStock() %>
                    </option>
                <%
                        }
                    } else {
                %>
                    <option disabled selected>No size available</option>
                <%
                    }
                %>
            </select>

            <label>Quantity</label>
            <input type="number" name="quantity" value="1" min="1">

            <button class="btn" type="submit">Add to Cart</button>
        </form>
    </div>
</div>

<section class="review-section">
    <h2>Reviews</h2>

    <% if (request.getParameter("review") != null) { %>
        <div class="success">Review submitted successfully.</div>
    <% } %>

    <% if (loggedUser != null) { %>
        <form method="post" action="${pageContext.request.contextPath}/products" class="review-form">
            <input type="hidden" name="productId" value="<%= product.getId() %>">

            <label>Rating</label>
            <select name="rating" required>
                <option value="5">★★★★★ 5 - Excellent</option>
                <option value="4">★★★★ 4 - Very Good</option>
                <option value="3">★★★ 3 - Good</option>
                <option value="2">★★ 2 - Average</option>
                <option value="1">★ 1 - Poor</option>
            </select>

            <label>Your Review</label>
            <textarea name="comment" placeholder="Write your review about this shoe..." required></textarea>

            <button class="btn" type="submit">Submit Review</button>
        </form>
    <% } else { %>
        <p>
            <a href="${pageContext.request.contextPath}/login">Login</a>
            to write a review.
        </p>
    <% } %>

    <div class="review-list">
        <%
            if (reviews != null && !reviews.isEmpty()) {
                for (Review r : reviews) {
        %>
            <div class="review">
                <strong><%= r.getUserName() %></strong>
                <p class="review-stars">
                    <% for (int i = 1; i <= 5; i++) { %>
                        <%= i <= r.getRating() ? "★" : "☆" %>
                    <% } %>
                </p>
                <p><%= r.getComment() %></p>
            </div>
        <%
                }
            } else {
        %>
            <p>No reviews yet. Be the first to review this shoe.</p>
        <%
            }
        %>
    </div>
</section>

<%@ include file="footer.jsp" %>