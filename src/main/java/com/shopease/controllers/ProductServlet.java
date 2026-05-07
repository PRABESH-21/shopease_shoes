package com.shopease.controllers;

import com.shopease.model.Product;
import com.shopease.model.User;
import com.shopease.service.BrandService;
import com.shopease.service.CategoryService;
import com.shopease.service.ProductService;
import com.shopease.service.ReviewService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final BrandService brandService = new BrandService();
    private final CategoryService categoryService = new CategoryService();
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String search = request.getParameter("search");
        String categoryParam = request.getParameter("category");

        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                Product product = productService.getProductById(id);

                if (product == null) {
                    response.sendRedirect(request.getContextPath() + "/error-404");
                    return;
                }

                request.setAttribute("product", product);
                request.setAttribute("sizes", productService.getProductSizes(id));
                request.setAttribute("images", productService.getProductImages(id));
                request.setAttribute("reviews", reviewService.getReviewsByProductId(id));
                request.setAttribute("averageRating", reviewService.getAverageRating(id));
                request.setAttribute("reviewCount", reviewService.getReviewCount(id));

                request.getRequestDispatcher("/WEB-INF/pages/product-detail.jsp").forward(request, response);
                return;

            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/error-404");
                return;
            }
        }

        if (search != null && !search.trim().isEmpty()) {
            request.setAttribute("products", productService.searchProducts(search.trim()));
            request.setAttribute("search", search.trim());
        } else if (categoryParam != null && !categoryParam.trim().isEmpty()) {
            try {
                int categoryId = Integer.parseInt(categoryParam);
                request.setAttribute("products", productService.getProductsByCategory(categoryId));
                request.setAttribute("selectedCategory", categoryId);
            } catch (NumberFormatException e) {
                request.setAttribute("products", productService.getAllProducts());
            }
        } else {
            request.setAttribute("products", productService.getAllProducts());
        }

        request.setAttribute("brands", brandService.getAllBrands());
        request.setAttribute("categories", categoryService.getAllCategories());

        request.getRequestDispatcher("/WEB-INF/pages/products.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            int rating = Integer.parseInt(request.getParameter("rating"));
            String comment = request.getParameter("comment");

            reviewService.addReview(user.getId(), productId, rating, comment);

            response.sendRedirect(request.getContextPath() + "/products?id=" + productId + "&review=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/products");
        }
    }
}