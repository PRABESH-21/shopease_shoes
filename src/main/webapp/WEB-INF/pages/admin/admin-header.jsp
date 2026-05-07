<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Panel - Shoes Store </title>

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">

    <!-- Responsive -->
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

<header class="admin-header">

    <!-- LEFT: TITLE -->
    <div class="admin-title">
        <h1>Admin Dashboard</h1>
    </div>

    <!-- CENTER: NAV -->
<nav class="admin-nav">
    <a href="${pageContext.request.contextPath}/admin">Dashboard</a>
    <a href="${pageContext.request.contextPath}/admin?action=products">Products</a>
    <a href="${pageContext.request.contextPath}/admin?action=orders">Orders</a>
    <a href="${pageContext.request.contextPath}/admin?action=users">Users</a>
    <a href="${pageContext.request.contextPath}/admin?action=messages">Messages</a>
    <a href="${pageContext.request.contextPath}/home">Back to Site</a>
</nav>

    <!-- RIGHT: LOGOUT -->
    <div class="admin-actions">
        <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
    </div>

</header>

<main class="admin-container">