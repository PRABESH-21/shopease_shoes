<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.*" %>
<%@ include file="admin-header.jsp" %>

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    List<Order> recentOrders = (List<Order>) request.getAttribute("recentOrders");
    List<User> users = (List<User>) request.getAttribute("users");

    Double totalRevenue = (Double) request.getAttribute("totalRevenue");
    Integer totalOrdersCount = (Integer) request.getAttribute("totalOrdersCount");
    Integer pendingOrdersCount = (Integer) request.getAttribute("pendingOrdersCount");
    Integer deliveredOrdersCount = (Integer) request.getAttribute("deliveredOrdersCount");
%>

<div class="dashboard-head">
    <div>
        <h2>Dashboard Overview</h2>
        <p>Welcome back, admin. Here is your Shoes Store performance summary.</p>
    </div>
    <a class="admin-action-btn" href="${pageContext.request.contextPath}/admin?action=products">Manage Products</a>
</div>

<div class="admin-stats">
    <div class="stat-card revenue-card">
        <span>Total Revenue</span>
        <h3>Rs. <%= totalRevenue == null ? 0 : totalRevenue %></h3>
        <p>Collected from non-cancelled orders</p>
    </div>

    <div class="stat-card">
        <span>Total Orders</span>
        <h3><%= totalOrdersCount == null ? 0 : totalOrdersCount %></h3>
        <p>All customer orders</p>
    </div>

    <div class="stat-card">
        <span>Pending Orders</span>
        <h3><%= pendingOrdersCount == null ? 0 : pendingOrdersCount %></h3>
        <p>Orders waiting for action</p>
    </div>

    <div class="stat-card">
        <span>Delivered Orders</span>
        <h3><%= deliveredOrdersCount == null ? 0 : deliveredOrdersCount %></h3>
        <p>Completed deliveries</p>
    </div>
</div>

<div class="dashboard-grid">
    <div class="admin-panel">
        <h3>Store Summary</h3>

        <div class="mini-stats">
            <div>
                <strong><%= products == null ? 0 : products.size() %></strong>
                <span>Products</span>
            </div>
            <div>
                <strong><%= users == null ? 0 : users.size() %></strong>
                <span>Users</span>
            </div>
            <div>
                <strong><%= orders == null ? 0 : orders.size() %></strong>
                <span>Orders</span>
            </div>
        </div>

        <div class="fake-chart">
            <div style="height:45%"></div>
            <div style="height:70%"></div>
            <div style="height:50%"></div>
            <div style="height:90%"></div>
            <div style="height:62%"></div>
            <div style="height:78%"></div>
        </div>
    </div>

    <div class="admin-panel">
        <h3>Quick Actions</h3>

        <div class="quick-actions">
            <a href="${pageContext.request.contextPath}/admin?action=addProduct">+ Add Product</a>
            <a href="${pageContext.request.contextPath}/admin?action=orders">View Orders</a>
            <a href="${pageContext.request.contextPath}/admin?action=users">Manage Users</a>
            <a href="${pageContext.request.contextPath}/home">Visit Website</a>
        </div>
    </div>
</div>

<div class="admin-panel recent-panel">
    <div class="panel-title-row">
        <h3>Recent Orders</h3>
        <a href="${pageContext.request.contextPath}/admin?action=orders">View All</a>
    </div>

    <table class="admin-dashboard-table">
        <tr>
            <th>Order ID</th>
            <th>Customer</th>
            <th>Total</th>
            <th>Status</th>
            <th>Payment</th>
            <th>Action</th>
        </tr>

        <% if (recentOrders != null && !recentOrders.isEmpty()) {
            for (Order o : recentOrders) { %>
                <tr>
                    <td>#<%= o.getId() %></td>
                    <td>
                        <strong><%= o.getCustomerName() %></strong><br>
                        <small><%= o.getCustomerEmail() %></small>
                    </td>
                    <td>Rs. <%= o.getTotalAmount() %></td>
                    <td><span class="status-pill <%= o.getStatus() %>"><%= o.getStatus() %></span></td>
                    <td><%= o.getPaymentMethod() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin?action=orderDetail&id=<%= o.getId() %>">View</a>
                    </td>
                </tr>
        <%  }
        } else { %>
            <tr>
                <td colspan="6">No recent orders found.</td>
            </tr>
        <% } %>
    </table>
</div>

<%@ include file="admin-footer.jsp" %>