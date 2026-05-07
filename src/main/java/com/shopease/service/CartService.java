package com.shopease.service;

import com.shopease.config.DBConfig;
import com.shopease.model.Cart;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartService {

    public boolean addToCart(int userId, int productId, int sizeId, int quantity) {
        String checkSql = "SELECT id, quantity FROM cart WHERE user_id=? AND product_id=? AND size_id=?";
        String updateSql = "UPDATE cart SET quantity=? WHERE id=?";
        String insertSql = "INSERT INTO cart (user_id, product_id, size_id, quantity) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {

            checkPs.setInt(1, userId);
            checkPs.setInt(2, productId);
            checkPs.setInt(3, sizeId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                int cartId = rs.getInt("id");
                int oldQty = rs.getInt("quantity");

                try (PreparedStatement updatePs = conn.prepareStatement(updateSql)) {
                    updatePs.setInt(1, oldQty + quantity);
                    updatePs.setInt(2, cartId);
                    return updatePs.executeUpdate() > 0;
                }
            } else {
                try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                    insertPs.setInt(1, userId);
                    insertPs.setInt(2, productId);
                    insertPs.setInt(3, sizeId);
                    insertPs.setInt(4, quantity);
                    return insertPs.executeUpdate() > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Cart> getCartByUserId(int userId) {
        List<Cart> cartItems = new ArrayList<>();

        String sql = """
                SELECT c.*, p.name, p.main_image, p.price, p.discount_price, ps.shoe_size
                FROM cart c
                JOIN products p ON c.product_id = p.id
                JOIN product_sizes ps ON c.size_id = ps.id
                WHERE c.user_id=?
                ORDER BY c.added_at DESC
                """;

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cart cart = new Cart();
                cart.setId(rs.getInt("id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setProductId(rs.getInt("product_id"));
                cart.setSizeId(rs.getInt("size_id"));
                cart.setQuantity(rs.getInt("quantity"));
                cart.setAddedAt(rs.getTimestamp("added_at"));
                cart.setProductName(rs.getString("name"));
                cart.setProductImage(rs.getString("main_image"));
                cart.setPrice(rs.getDouble("price"));

                double discount = rs.getDouble("discount_price");
                cart.setDiscountPrice(rs.wasNull() ? null : discount);

                cart.setShoeSize(rs.getString("shoe_size"));

                cartItems.add(cart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cartItems;
    }

    public boolean updateQuantity(int cartId, int quantity) {
        String sql = "UPDATE cart SET quantity=? WHERE id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean removeFromCart(int cartId) {
        String sql = "DELETE FROM cart WHERE id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean clearCart(int userId) {
        String sql = "DELETE FROM cart WHERE user_id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() >= 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public double getCartTotal(int userId) {
        double total = 0;

        for (Cart cart : getCartByUserId(userId)) {
            total += cart.getSubtotal();
        }

        return total;
    }
}