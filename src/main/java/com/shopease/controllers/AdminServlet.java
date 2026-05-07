package com.shopease.controllers;

import com.shopease.model.Product;
import com.shopease.service.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final BrandService brandService = new BrandService();
    private final CategoryService categoryService = new CategoryService();
    private final OrderService orderService = new OrderService();
    private final UserService userService = new UserService();
    private final ContactService contactService = new ContactService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            List<Product> products = productService.getAllProducts();

            request.setAttribute("products", products);
            request.setAttribute("orders", orderService.getAllOrders());
            request.setAttribute("recentOrders", orderService.getRecentOrders(5));
            request.setAttribute("users", userService.getAllUsers());

            request.setAttribute("totalRevenue", orderService.getTotalRevenue());
            request.setAttribute("totalOrdersCount", orderService.getTotalOrdersCount());
            request.setAttribute("pendingOrdersCount", orderService.getPendingOrdersCount());
            request.setAttribute("deliveredOrdersCount", orderService.getDeliveredOrdersCount());

            request.getRequestDispatcher("/WEB-INF/pages/admin/dashboard.jsp").forward(request, response);
            return;
        }

        switch (action) {
            case "products":
                request.setAttribute("products", productService.getAllProducts());
                request.getRequestDispatcher("/WEB-INF/pages/admin/products.jsp").forward(request, response);
                break;

            case "addProduct":
                request.setAttribute("brands", brandService.getAllBrands());
                request.setAttribute("categories", categoryService.getAllCategories());
                request.getRequestDispatcher("/WEB-INF/pages/admin/product-form.jsp").forward(request, response);
                break;

            case "editProduct":
                int productId = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("product", productService.getProductById(productId));
                request.setAttribute("brands", brandService.getAllBrands());
                request.setAttribute("categories", categoryService.getAllCategories());
                request.getRequestDispatcher("/WEB-INF/pages/admin/product-form.jsp").forward(request, response);
                break;

            case "deleteProduct":
                productService.deleteProduct(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect(request.getContextPath() + "/admin?action=products");
                break;

            case "orders":
                request.setAttribute("orders", orderService.getAllOrders());
                request.getRequestDispatcher("/WEB-INF/pages/admin/orders.jsp").forward(request, response);
                break;

            case "orderDetail":
                request.setAttribute("order", orderService.getOrderById(Integer.parseInt(request.getParameter("id"))));
                request.getRequestDispatcher("/WEB-INF/pages/admin/order-detail.jsp").forward(request, response);
                break;

            case "users":
                request.setAttribute("users", userService.getAllUsers());
                request.getRequestDispatcher("/WEB-INF/pages/admin/users.jsp").forward(request, response);
                break;

            case "messages":
                request.setAttribute("messages", contactService.getAllMessages());
                request.getRequestDispatcher("/WEB-INF/pages/admin/messages.jsp").forward(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/admin");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String action = request.getParameter("action");

        if ("saveProduct".equals(action)) {
            Product product = new Product();

            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                product.setId(Integer.parseInt(id));
            }

            product.setName(request.getParameter("name"));
            product.setDescription(request.getParameter("description"));
            product.setPrice(Double.parseDouble(request.getParameter("price")));

            String discount = request.getParameter("discountPrice");
            if (discount != null && !discount.isEmpty()) {
                product.setDiscountPrice(Double.parseDouble(discount));
            }

            product.setBrandId(Integer.parseInt(request.getParameter("brandId")));
            product.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
            product.setGender(request.getParameter("gender"));
            product.setShoeType(request.getParameter("shoeType"));
            product.setColor(request.getParameter("color"));
            product.setMaterial(request.getParameter("material"));
            product.setMainImage(request.getParameter("mainImage"));

            product.setFeatured(request.getParameter("featured") != null);
            product.setNewArrival(request.getParameter("newArrival") != null);
            product.setBestSeller(request.getParameter("bestSeller") != null);
            product.setStatus("active");

            if (product.getId() > 0) {
                productService.updateProduct(product);
            } else {
                productService.addProduct(product);
            }

            response.sendRedirect(request.getContextPath() + "/admin?action=products");
            return;
        }

        if ("updateOrderStatus".equals(action)) {
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            String status = request.getParameter("status");

            orderService.updateOrderStatus(orderId, status);

            response.sendRedirect(request.getContextPath() + "/admin?action=orderDetail&id=" + orderId);
        }
    }
}