package com.shopease.controllers;

import com.shopease.model.User;
import com.shopease.service.CartService;
import com.shopease.service.OrderService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private CartService cartService = new CartService();
    private OrderService orderService = new OrderService();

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

        request.setAttribute("cartItems", cartService.getCartByUserId(user.getId()));
        request.setAttribute("cartTotal", cartService.getCartTotal(user.getId()));
        request.getRequestDispatcher("/WEB-INF/pages/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        User user = getLoggedUser(request);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String shippingAddress = request.getParameter("shippingAddress");
        String paymentMethod = request.getParameter("paymentMethod");

        int orderId = orderService.createOrder(user.getId(), shippingAddress, paymentMethod);

        if (orderId > 0) {
            response.sendRedirect(request.getContextPath() + "/orders?id=" + orderId);
        } else {
            request.setAttribute("error", "Checkout failed. Please check stock or cart.");
            request.setAttribute("cartItems", cartService.getCartByUserId(user.getId()));
            request.setAttribute("cartTotal", cartService.getCartTotal(user.getId()));
            request.getRequestDispatcher("/WEB-INF/pages/checkout.jsp").forward(request, response);
        }
    }
}