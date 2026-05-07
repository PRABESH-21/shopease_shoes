package com.shopease.controllers;

import com.shopease.service.UserService;
import com.shopease.util.CookieUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Remove remember me token
        String token = CookieUtil.getCookie(request, "remember_token");
        if (token != null) {
            userService.deleteRememberToken(token);
            CookieUtil.deleteCookie(response, "remember_token");
        }

        // Destroy session
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // Redirect safely
        response.sendRedirect(request.getContextPath() + "/login?logout=true");
    }
}