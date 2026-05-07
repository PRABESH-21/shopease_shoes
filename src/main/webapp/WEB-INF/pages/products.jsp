<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Product, com.shopease.model.Category, com.shopease.model.Brand" %>
<%@ include file="header.jsp" %>

<section class="page-hero">
    <div>
        <span class="eyebrow">Premium Collection</span>
        <h1>All Shoes</h1>
        <p>Explore sneakers from Nike, Adidas, Jordan, Puma and New Balance.</p>
    </div>
</section>

<form method="get" action="${pageContext.request.contextPath}/products" class="search-box">
    <input 
        type="text" 
        name="search" 
        placeholder="Search Nike, Jordan, Adidas, Puma..." 
        value="<%= request.getAttribute("search") == null ? "" : request.getAttribute("search") %>"
    >
    <button class="btn" type="submit">Search</button>
</form>

<div class="category-links">
    <a href="${pageContext.request.contextPath}/products">All</a>

<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    if (categories != null) {
        for (Category c : categories) {
%>
    <a href="${pageContext.request.contextPath}/products?category=<%= c.getId() %>">
        <%= c.getName() %>
    </a>
<%
        }
    }
%>
</div>

<div class="products-topbar">
    <h2>Available Sneakers</h2>
    <p>
        <%
            List<Product> products = (List<Product>) request.getAttribute("products");
            int count = products == null ? 0 : products.size();
        %>
        Showing <strong><%= count %></strong> products
    </p>
</div>

<div class="product-grid">
<%
    if (products != null && !products.isEmpty()) {
        for (Product p : products) {
            String brandName = p.getBrandName() == null || p.getBrandName().trim().isEmpty()
                    ? "Premium"
                    : p.getBrandName();

            String shoeType = p.getShoeType() == null || p.getShoeType().trim().isEmpty()
                    ? "Sneaker"
                    : p.getShoeType();
%>

    <div class="product-card">
        <div class="product-badge"><%= brandName %></div>

        <img 
            src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" 
            alt="<%= p.getName() %>"
        >

        <div class="product-info">
            <p class="product-brand"><%= brandName %> | <%= shoeType %></p>
            <h3><%= p.getName() %></h3>

            <p class="product-desc">
                <%= p.getDescription() == null ? "Premium sneaker for daily style and comfort." : p.getDescription() %>
            </p>

            <div class="price-row">
                <% if (p.hasDiscount()) { %>
                    <span class="old-price">Rs. <%= p.getPrice() %></span>
                    <strong>Rs. <%= p.getDiscountPrice() %></strong>
                <% } else { %>
                    <strong>Rs. <%= p.getPrice() %></strong>
                <% } %>
            </div>

            <a class="btn" href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                View Details
            </a>
        </div>
    </div>

<%
        }
    } else {
%>

    <div class="empty-state">
        <h2>No Shoes Found</h2>
        <p>Try searching another brand or category.</p>
        <a class="btn" href="${pageContext.request.contextPath}/products">View All Shoes</a>
    </div>

<%
    }
%>
</div>

<%@ include file="footer.jsp" %>