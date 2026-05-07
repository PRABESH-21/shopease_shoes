package com.shopease.service;

import com.shopease.config.DBConfig;
import com.shopease.model.Brand;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BrandService {

    public List<Brand> getAllBrands() {
        List<Brand> brands = new ArrayList<>();

        String sql = "SELECT * FROM brands ORDER BY name";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Brand brand = new Brand();
                brand.setId(rs.getInt("id"));
                brand.setName(rs.getString("name"));
                brand.setDescription(rs.getString("description"));
                brand.setLogoUrl(rs.getString("logo_url"));
                brand.setCreatedAt(rs.getTimestamp("created_at"));
                brands.add(brand);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return brands;
    }

    public Brand getBrandById(int id) {
        String sql = "SELECT * FROM brands WHERE id=?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Brand brand = new Brand();
                brand.setId(rs.getInt("id"));
                brand.setName(rs.getString("name"));
                brand.setDescription(rs.getString("description"));
                brand.setLogoUrl(rs.getString("logo_url"));
                brand.setCreatedAt(rs.getTimestamp("created_at"));
                return brand;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}