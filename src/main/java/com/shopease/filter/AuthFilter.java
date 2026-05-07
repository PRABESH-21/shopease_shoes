package com.shopease.filter;

import com.shopease.model.User;
import com.shopease.service.UserService;
import com.shopease.util.CookieUtil;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebFilter(urlPatterns = {
        "/cart",
        "/checkout",
        "/orders",
        "/profile"
})
public class AuthFilter implements Filter {

    private UserService userService = new UserService();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            chain.doFilter(request, response);
            return;
        }

        String rememberToken = CookieUtil.getCookie(req, "remember_token");

        if (rememberToken != null) {
            User user = userService.getUserByRememberToken(rememberToken);

            if (user != null) {
                HttpSession newSession = req.getSession(true);
                newSession.setAttribute("user", user);
                newSession.setAttribute("userId", user.getId());
                newSession.setAttribute("role", user.getRole());

                chain.doFilter(request, response);
                return;
            }
        }

        res.sendRedirect(req.getContextPath() + "/login");
    }
}