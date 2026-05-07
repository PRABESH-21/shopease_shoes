<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="auth-container register-auth">

    <!-- LEFT SIDE -->
    <div class="auth-left">

        <h2>Create Account ✨</h2>
        <p>Join ShopEase and start shopping premium sneakers.</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="auth-error"><%= request.getAttribute("error") %></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/register">

            <div class="input-group">
                <label>Full Name</label>
                <input type="text" name="fullName" placeholder="Enter full name" required>
            </div>

            <div class="input-group">
                <label>Email</label>
                <input type="email" name="email" placeholder="Enter email address" required>
            </div>

            <div class="input-group">
                <label>Phone</label>
                <input type="text" name="phone" placeholder="Enter phone number" required>
            </div>

            <div class="input-group">
                <label>Address</label>
                <textarea name="address" placeholder="Enter delivery address"></textarea>
            </div>

            <!-- PASSWORD WITH EYE ICON -->
            <div class="input-group password-group">
                <label>Password</label>

                <div class="password-wrapper">
                    <input type="password" id="registerPassword" name="password" placeholder="Create password" required>

                    <span class="toggle-password" onclick="toggleRegisterPassword()">
                        👁
                    </span>
                </div>
            </div>

            <button class="auth-btn" type="submit">Register</button>

            <p class="auth-switch">
                Already have an account?
                <a href="${pageContext.request.contextPath}/login">Login</a>
            </p>

        </form>
    </div>

    <!-- RIGHT SIDE -->
    <div class="auth-right">
        <img src="${pageContext.request.contextPath}/images/logo/register.jpg.jpeg" alt="Register Image">

        <div class="auth-overlay">
            <h1>Join ShopEase</h1>
            <p>Step into premium sneaker shopping.</p>
        </div>
    </div>

</div>

<script>
function toggleRegisterPassword() {
    const input = document.getElementById("registerPassword");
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