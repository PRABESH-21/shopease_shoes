package com.shopease.controllers;

import com.shopease.model.User;
import com.shopease.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private UserService userService = new UserService();

    private User getLoggedUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session == null ? null : (User) session.getAttribute("user");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = getLoggedUser(request);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setAttribute("user", userService.getUserById(user.getId()));
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        User sessionUser = getLoggedUser(request);

        if (sessionUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = new User();
        user.setId(sessionUser.getId());
        user.setFullName(request.getParameter("fullName"));
        user.setPhone(request.getParameter("phone"));
        user.setAddress(request.getParameter("address"));

        boolean success = userService.updateProfile(user);

        if (success) {
            User updatedUser = userService.getUserById(sessionUser.getId());
            request.getSession().setAttribute("user", updatedUser);
            request.setAttribute("success", "Profile updated successfully.");
        } else {
            request.setAttribute("error", "Profile update failed.");
        }

        request.setAttribute("user", userService.getUserById(sessionUser.getId()));
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }
}