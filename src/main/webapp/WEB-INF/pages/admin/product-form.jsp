<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.*" %>
<%@ include file="admin-header.jsp" %>

<%
Product product = (Product) request.getAttribute("product");
List<Brand> brands = (List<Brand>) request.getAttribute("brands");
List<Category> categories = (List<Category>) request.getAttribute("categories");
%>

<h2><%= product == null ? "Add Product" : "Edit Product" %></h2>

<form method="post" action="${pageContext.request.contextPath}/admin">
    <input type="hidden" name="action" value="saveProduct">

    <% if (product != null) { %>
        <input type="hidden" name="id" value="<%= product.getId() %>">
    <% } %>

    <label>Name</label>
    <input type="text" name="name" value="<%= product != null ? product.getName() : "" %>">

    <label>Description</label>
    <textarea name="description"><%= product != null ? product.getDescription() : "" %></textarea>

    <label>Price</label>
    <input type="number" name="price" value="<%= product != null ? product.getPrice() : "" %>">

    <label>Discount Price</label>
    <input type="number" name="discountPrice" value="<%= product != null ? product.getDiscountPrice() : "" %>">

    <label>Brand</label>
    <select name="brandId">
        <% for (Brand b : brands) { %>
            <option value="<%= b.getId() %>"><%= b.getName() %></option>
        <% } %>
    </select>

    <label>Category</label>
    <select name="categoryId">
        <% for (Category c : categories) { %>
            <option value="<%= c.getId() %>"><%= c.getName() %></option>
        <% } %>
    </select>

    <label>Image</label>
    <input type="text" name="mainImage" value="<%= product != null ? product.getMainImage() : "" %>">

    <button type="submit">Save</button>
</form>

<%@ include file="admin-footer.jsp" %>