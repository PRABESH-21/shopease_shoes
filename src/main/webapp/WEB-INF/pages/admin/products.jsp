<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Product" %>
<%@ include file="admin-header.jsp" %>

<h2>Manage Products</h2>

<a class="btn" href="${pageContext.request.contextPath}/admin?action=addProduct">Add Product</a>

<table>
<tr>
    <th>ID</th>
    <th>Image</th> <!-- ✅ NEW COLUMN -->
    <th>Name</th>
    <th>Price</th>
    <th>Action</th>
</tr>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
for (Product p : products) {
%>
<tr>
    <td><%= p.getId() %></td>

    <!-- ✅ IMAGE COLUMN -->
    <td>
        <img class="admin-product-img"
             src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>"
             alt="<%= p.getName() %>">
    </td>

    <td><%= p.getName() %></td>
    <td>Rs. <%= p.getPrice() %></td>

    <td>
        <a href="${pageContext.request.contextPath}/admin?action=editProduct&id=<%= p.getId() %>">Edit</a>
        |
        <a href="${pageContext.request.contextPath}/admin?action=deleteProduct&id=<%= p.getId() %>">Delete</a>
    </td>
</tr>
<% } %>

</table>

<%@ include file="admin-footer.jsp" %>