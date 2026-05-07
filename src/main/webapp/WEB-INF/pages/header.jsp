<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.shopease.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
    <title> Shoes Store</title>

    <!-- Google Font (Premium Look) -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;800&display=swap" rel="stylesheet">

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

    <!-- Responsive -->
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>

<body>

<header class="header">

    <!-- ================= LOGO ================= -->
    <div class="logo">
        <a href="${pageContext.request.contextPath}/home">
            <img src="${pageContext.request.contextPath}/images/logo/logo.jpg" alt="ShopEase Logo">
            <div class="logo-text">
                <span class="brand">Shop Store </span>
                <span class="tagline">Premium Shoes</span>
            </div>
        </a>
    </div>

    <!-- ================= NAVIGATION ================= -->
<nav>

    <a href="${pageContext.request.contextPath}/home">Home</a>
    <a href="${pageContext.request.contextPath}/products">Shoes</a>
    <a href="${pageContext.request.contextPath}/cart">Cart</a>
    <a href="${pageContext.request.contextPath}/orders">Orders</a>
    <a href="${pageContext.request.contextPath}/contact">Contact Us</a>

    <% if (user == null) { %>

        <a href="${pageContext.request.contextPath}/login">Login</a>
        <a href="${pageContext.request.contextPath}/register">Register</a>

    <% } else { %>

        <a href="${pageContext.request.contextPath}/profile">
            👤 <%= user.getFullName() %>
        </a>

        <% if ("admin".equalsIgnoreCase(user.getRole())) { %>
            <a href="${pageContext.request.contextPath}/admin">Admin</a>
        <% } %>

        <a href="${pageContext.request.contextPath}/logout">Logout</a>

    <% } %>

</nav>

</header>

<main class="container">