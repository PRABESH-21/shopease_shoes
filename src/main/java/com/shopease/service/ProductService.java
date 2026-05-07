package com.shopease.service;

import com.shopease.config.DBConfig;
import com.shopease.model.Product;
import com.shopease.model.ProductImage;
import com.shopease.model.ProductSize;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private Product mapProduct(ResultSet rs) throws SQLException {
        Product product = new Product();

        product.setId(rs.getInt("id"));
        product.setName(rs.getString("name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getDouble("price"));

        double discount = rs.getDouble("discount_price");
        product.setDiscountPrice(rs.wasNull() ? null : discount);

        product.setBrandId(rs.getInt("brand_id"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setGender(rs.getString("gender"));
        product.setShoeType(rs.getString("shoe_type"));
        product.setColor(rs.getString("color"));
        product.setMaterial(rs.getString("material"));
        product.setMainImage(rs.getString("main_image"));
        product.setFeatured(rs.getBoolean("is_featured"));
        product.setNewArrival(rs.getBoolean("is_new_arrival"));
        product.setBestSeller(rs.getBoolean("is_best_seller"));
        product.setStatus(rs.getString("status"));
        product.setCreatedAt(rs.getTimestamp("created_at"));

        try {
            product.setBrandName(rs.getString("brand_name"));
            product.setCategoryName(rs.getString("category_name"));
        } catch (Exception ignored) {
        }

        return product;
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        String sql = """
                SELECT p.*, b.name AS brand_name, c.name AS category_name
                FROM products p
                LEFT JOIN brands b ON p.brand_id = b.id
                LEFT JOIN categories c ON p.category_id = c.id
                WHERE p.status='active'
                ORDER BY p.id ASC
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    public List<Product> getProductsByBrand(int brandId) {
        List<Product> products = new ArrayList<>();

        String sql = """
                SELECT p.*, b.name AS brand_name, c.name AS category_name
                FROM products p
                LEFT JOIN brands b ON p.brand_id = b.id
                LEFT JOIN categories c ON p.category_id = c.id
                WHERE p.status='active' AND p.brand_id=?
                ORDER BY p.id ASC
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, brandId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    public List<Product> getFeaturedProducts() {
        return getProductsByFlag("is_featured");
    }

    public List<Product> getNewArrivals() {
        return getProductsByFlag("is_new_arrival");
    }

    public List<Product> getBestSellers() {
        return getProductsByFlag("is_best_seller");
    }

    private List<Product> getProductsByFlag(String flagColumn) {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, b.name AS brand_name, c.name AS category_name " +
                "FROM products p " +
                "LEFT JOIN brands b ON p.brand_id=b.id " +
                "LEFT JOIN categories c ON p.category_id=c.id " +
                "WHERE p.status='active' AND p." + flagColumn + "=TRUE " +
                "ORDER BY p.id ASC";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    public Product getProductById(int id) {
        String sql = """
                SELECT p.*, b.name AS brand_name, c.name AS category_name
                FROM products p
                LEFT JOIN brands b ON p.brand_id = b.id
                LEFT JOIN categories c ON p.category_id = c.id
                WHERE p.id=? AND p.status='active'
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Product> searchProducts(String keyword) {
        List<Product> products = new ArrayList<>();

        String sql = """
                SELECT p.*, b.name AS brand_name, c.name AS category_name
                FROM products p
                LEFT JOIN brands b ON p.brand_id=b.id
                LEFT JOIN categories c ON p.category_id=c.id
                WHERE p.status='active'
                AND (
                    p.name LIKE ?
                    OR p.description LIKE ?
                    OR b.name LIKE ?
                    OR c.name LIKE ?
                    OR p.shoe_type LIKE ?
                    OR p.gender LIKE ?
                )
                ORDER BY p.id ASC
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String search = "%" + keyword + "%";
            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);
            ps.setString(5, search);
            ps.setString(6, search);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    public List<Product> getProductsByCategory(int categoryId) {
        List<Product> products = new ArrayList<>();

        String sql = """
                SELECT p.*, b.name AS brand_name, c.name AS category_name
                FROM products p
                LEFT JOIN brands b ON p.brand_id=b.id
                LEFT JOIN categories c ON p.category_id=c.id
                WHERE p.status='active' AND p.category_id=?
                ORDER BY p.id ASC
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    public List<ProductSize> getProductSizes(int productId) {
        List<ProductSize> sizes = new ArrayList<>();

        String sql = "SELECT * FROM product_sizes WHERE product_id=? ORDER BY shoe_size";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductSize size = new ProductSize();
                    size.setId(rs.getInt("id"));
                    size.setProductId(rs.getInt("product_id"));
                    size.setShoeSize(rs.getString("shoe_size"));
                    size.setStock(rs.getInt("stock"));
                    sizes.add(size);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sizes;
    }

    public List<ProductImage> getProductImages(int productId) {
        List<ProductImage> images = new ArrayList<>();

        String sql = "SELECT * FROM product_images WHERE product_id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductImage image = new ProductImage();
                    image.setId(rs.getInt("id"));
                    image.setProductId(rs.getInt("product_id"));
                    image.setImageUrl(rs.getString("image_url"));
                    images.add(image);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return images;
    }

    public boolean addProduct(Product product) {
        String sql = """
                INSERT INTO products
                (name, description, price, discount_price, brand_id, category_id, gender, shoe_type,
                 color, material, main_image, is_featured, is_new_arrival, is_best_seller, status)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setDouble(3, product.getPrice());

            if (product.getDiscountPrice() == null) {
                ps.setNull(4, Types.DECIMAL);
            } else {
                ps.setDouble(4, product.getDiscountPrice());
            }

            ps.setInt(5, product.getBrandId());
            ps.setInt(6, product.getCategoryId());
            ps.setString(7, product.getGender());
            ps.setString(8, product.getShoeType());
            ps.setString(9, product.getColor());
            ps.setString(10, product.getMaterial());
            ps.setString(11, product.getMainImage());
            ps.setBoolean(12, product.isFeatured());
            ps.setBoolean(13, product.isNewArrival());
            ps.setBoolean(14, product.isBestSeller());
            ps.setString(15, product.getStatus() == null ? "active" : product.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateProduct(Product product) {
        String sql = """
                UPDATE products
                SET name=?, description=?, price=?, discount_price=?, brand_id=?, category_id=?,
                    gender=?, shoe_type=?, color=?, material=?, main_image=?, is_featured=?,
                    is_new_arrival=?, is_best_seller=?, status=?
                WHERE id=?
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setDouble(3, product.getPrice());

            if (product.getDiscountPrice() == null) {
                ps.setNull(4, Types.DECIMAL);
            } else {
                ps.setDouble(4, product.getDiscountPrice());
            }

            ps.setInt(5, product.getBrandId());
            ps.setInt(6, product.getCategoryId());
            ps.setString(7, product.getGender());
            ps.setString(8, product.getShoeType());
            ps.setString(9, product.getColor());
            ps.setString(10, product.getMaterial());
            ps.setString(11, product.getMainImage());
            ps.setBoolean(12, product.isFeatured());
            ps.setBoolean(13, product.isNewArrival());
            ps.setBoolean(14, product.isBestSeller());
            ps.setString(15, product.getStatus() == null ? "active" : product.getStatus());
            ps.setInt(16, product.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteProduct(int productId) {
        String sql = "UPDATE products SET status='inactive' WHERE id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}