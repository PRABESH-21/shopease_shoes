package com.shopease.controllers;

import com.shopease.model.User;
import com.shopease.service.UserService;
import com.shopease.util.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.UUID;

@WebServlet({"/forgot-password", "/reset-password"})
public class ResetPasswordServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if ("/forgot-password".equals(path)) {
            request.getRequestDispatcher("/WEB-INF/pages/forgot-password.jsp").forward(request, response);
            return;
        }

        String token = request.getParameter("token");

        if (token == null || userService.getUserByResetToken(token) == null) {
            request.setAttribute("error", "Invalid or expired reset token.");
            request.getRequestDispatcher("/WEB-INF/pages/forgot-password.jsp").forward(request, response);
            return;
        }

        request.setAttribute("token", token);
        request.getRequestDispatcher("/WEB-INF/pages/reset-password.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if ("/forgot-password".equals(path)) {
            String email = request.getParameter("email");

            User user = userService.getUserByEmail(email);

            if (user == null) {
                request.setAttribute("error", "No account found with this email.");
                request.getRequestDispatcher("/WEB-INF/pages/forgot-password.jsp").forward(request, response);
                return;
            }

            String token = UUID.randomUUID().toString();
            userService.saveResetToken(email, token);

            String resetLink = request.getRequestURL().toString()
                    .replace("forgot-password", "reset-password")
                    + "?token=" + token;

            request.setAttribute("success", "Reset link generated. Use this link:");
            request.setAttribute("resetLink", resetLink);
            request.getRequestDispatcher("/WEB-INF/pages/forgot-password.jsp").forward(request, response);
            return;
        }

        String token = request.getParameter("token");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        User user = userService.getUserByResetToken(token);

        if (user == null) {
            request.setAttribute("error", "Invalid or expired token.");
            request.getRequestDispatcher("/WEB-INF/pages/forgot-password.jsp").forward(request, response);
            return;
        }

        if (!ValidationUtil.isValidPassword(password)) {
            request.setAttribute("error", "Password must be at least 6 characters.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/pages/reset-password.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/pages/reset-password.jsp").forward(request, response);
            return;
        }

        userService.updatePassword(user.getId(), password);
        response.sendRedirect(request.getContextPath() + "/login?reset=true");
    }
}