package com.shopease.controllers;

import com.shopease.model.Order;
import com.shopease.model.User;
import com.shopease.service.OrderService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {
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

        String idParam = request.getParameter("id");

        if (idParam != null) {
            int orderId = Integer.parseInt(idParam);
            Order order = orderService.getOrderById(orderId);

            if (order == null || (!user.isAdmin() && order.getUserId() != user.getId())) {
                response.sendRedirect(request.getContextPath() + "/error-404");
                return;
            }

            request.setAttribute("order", order);
            request.getRequestDispatcher("/WEB-INF/pages/order-detail.jsp").forward(request, response);
            return;
        }

        request.setAttribute("orders", orderService.getOrdersByUserId(user.getId()));
        request.getRequestDispatcher("/WEB-INF/pages/orders.jsp").forward(request, response);
    }
}