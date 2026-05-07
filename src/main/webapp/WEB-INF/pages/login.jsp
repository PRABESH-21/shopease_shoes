<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="auth-container">

    <!-- LEFT SIDE -->
    <div class="auth-left">
        <h2>Welcome Back</h2>
        <p>Login to continue shopping premium sneakers.</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="auth-error"><%= request.getAttribute("error") %></div>
        <% } %>

        <% if (request.getParameter("registered") != null) { %>
            <div class="auth-success">Registration successful. Please login.</div>
        <% } %>

        <% if (request.getParameter("reset") != null) { %>
            <div class="auth-success">Password reset successful.</div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/login">

            <!-- EMAIL -->
            <div class="input-group">
                <label>Email</label>
                <input type="email" name="email" placeholder="Enter your email" required>
            </div>

            <!-- PASSWORD WITH EYE ICON -->
            <div class="input-group password-group">
                <label>Password</label>

                <div class="password-wrapper">
                    <input type="password" id="password" name="password" placeholder="Enter password" required>

                    <span class="toggle-password" onclick="togglePassword()">
                        👁
                    </span>
                </div>
            </div>

            <!-- OPTIONS -->
            <div class="auth-options">
                <label>
                    <input type="checkbox" name="remember"> Remember me
                </label>

                <a href="${pageContext.request.contextPath}/forgot-password">
                    Forgot password?
                </a>
            </div>

            <!-- BUTTON -->
            <button class="auth-btn" type="submit">Login</button>

            <!-- SWITCH -->
            <p class="auth-switch">
                Don’t have an account?
                <a href="${pageContext.request.contextPath}/register">Register</a>
            </p>

        </form>
    </div>

    <!-- RIGHT SIDE -->
    <div class="auth-right">
        <img src="${pageContext.request.contextPath}/images/logo/login.jpg" alt="Login Image">

        <div class="auth-overlay">
            <h1>Welcome Back</h1>
            <p>Step into your premium sneaker world.</p>
        </div>
    </div>

</div>

<!-- PASSWORD TOGGLE SCRIPT -->
<script>
function togglePassword() {
    const input = document.getElementById("password");
    const icon = document.querySelector(".toggle-password");

    if (input.type === "password") {
        input.type = "text";
        icon.textContent = "👁";
    } else {
        input.type = "password";
        icon.textContent = "👁";
    }
}
</script>

<%@ include file="footer.jsp" %>