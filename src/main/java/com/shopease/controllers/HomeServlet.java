package com.shopease.controllers;

import com.shopease.service.ProductService;
import com.shopease.service.BrandService;
import com.shopease.service.CategoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final BrandService brandService = new BrandService();
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Brand-wise products for home.jsp
        request.setAttribute("nike", productService.getProductsByBrand(1));
        request.setAttribute("adidas", productService.getProductsByBrand(2));
        request.setAttribute("jordan", productService.getProductsByBrand(3));
        request.setAttribute("puma", productService.getProductsByBrand(4));
        request.setAttribute("nb", productService.getProductsByBrand(5));

        // Extra data if needed later
        request.setAttribute("featuredProducts", productService.getFeaturedProducts());
        request.setAttribute("newArrivals", productService.getNewArrivals());
        request.setAttribute("bestSellers", productService.getBestSellers());
        request.setAttribute("brands", brandService.getAllBrands());
        request.setAttribute("categories", categoryService.getAllCategories());

        request.getRequestDispatcher("/WEB-INF/pages/home.jsp").forward(request, response);
    }
}