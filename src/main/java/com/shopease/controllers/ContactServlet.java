package com.shopease.controllers;

import com.shopease.model.ContactMessage;
import com.shopease.service.ContactService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/contact")
public class ContactServlet extends HttpServlet {

    private final ContactService contactService = new ContactService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/pages/contact.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ContactMessage msg = new ContactMessage();
        msg.setName(request.getParameter("name"));
        msg.setEmail(request.getParameter("email"));
        msg.setSubject(request.getParameter("subject"));
        msg.setMessage(request.getParameter("message"));

        boolean saved = contactService.saveMessage(msg);

        if (saved) {
            response.sendRedirect(request.getContextPath() + "/contact?success=true");
        } else {
            request.setAttribute("error", "Message could not be sent.");
            request.getRequestDispatcher("/WEB-INF/pages/contact.jsp").forward(request, response);
        }
    }
}