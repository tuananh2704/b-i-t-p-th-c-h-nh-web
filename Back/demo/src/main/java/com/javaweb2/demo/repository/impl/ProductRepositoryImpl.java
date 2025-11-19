package com.javaweb2.demo.repository.impl;

import com.javaweb2.demo.repository.ProductRepository;
import com.javaweb2.demo.repository.entity.ProductEntity;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final String DB_URL = "jdbc:mysql://localhost:3306/ql_cuahang"; 
    private final String USER = "root";
    private final String PASS = "Tuananh27@";

    // Hàm hỗ trợ ánh xạ từ ResultSet sang ProductEntity
    private ProductEntity mapRowToProduct(ResultSet rs) throws SQLException {
        ProductEntity e = new ProductEntity();
        e.setId(rs.getLong("id"));
        e.setMaMatHang(rs.getString("maMatHang"));
        e.setTenMatHang(rs.getString("tenMatHang"));
        e.setMoTa(rs.getString("moTa"));
        e.setDonViTinh(rs.getString("donViTinh"));
        e.setDonGia(rs.getDouble("donGia"));
        e.setSoLuongTon(rs.getInt("soLuongTon"));
        e.setImageUrl(rs.getString("image_url"));
        e.setCategory(rs.getString("category"));
        return e;
    }

    // -----------------------------------------------------------------
    // ✅ Phương thức cũ: findAll (ĐÃ ĐIỀN ĐẦY ĐỦ LOGIC THỰC THI)
    // -----------------------------------------------------------------
    @Override
    public List<ProductEntity> findAll(String name, String category) {
        
        // 1. Xây dựng SQL
        StringBuilder sql = new StringBuilder("SELECT * FROM mathang WHERE 1=1 ");
        List<String> params = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            sql.append(" AND LOWER(tenMatHang) LIKE LOWER(?) ");
            params.add("%" + name + "%");
        }
        if (category != null && !category.isEmpty()) {
            sql.append(" AND LOWER(category) = LOWER(?) ");
            params.add(category.toLowerCase());
        }

        List<ProductEntity> result = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            // 2. Đặt tham số
            for (int i = 0; i < params.size(); i++) {
                pstmt.setString(i + 1, params.get(i));
            }

            // 3. Thực thi và ánh xạ
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                // Sử dụng hàm hỗ trợ ánh xạ
                result.add(mapRowToProduct(rs));
            }

        } catch (Exception ex) {
            // Ném RuntimeException để lỗi không bị nuốt (swallow)
            ex.printStackTrace();
            throw new RuntimeException("Lỗi JDBC khi tìm kiếm sản phẩm.", ex); 
        }
        return result;
    }

    // -----------------------------------------------------------------
    // ✅ Phương thức mới: CẬP NHẬT SẢN PHẨM (UPDATE) - Giữ nguyên logic
    // -----------------------------------------------------------------
    @Override
    public void update(ProductEntity product) {
        String sql = "UPDATE mathang SET maMatHang=?, tenMatHang=?, moTa=?, donViTinh=?, donGia=?, soLuongTon=?, image_url=?, category=? WHERE id=?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // ... (Logic đặt tham số đã có) ...
            pstmt.setString(1, product.getMaMatHang());
            pstmt.setString(2, product.getTenMatHang());
            pstmt.setString(3, product.getMoTa());
            pstmt.setString(4, product.getDonViTinh());
            pstmt.setDouble(5, product.getDonGia());
            pstmt.setInt(6, product.getSoLuongTon());
            pstmt.setString(7, product.getImageUrl());
            pstmt.setString(8, product.getCategory());
            pstmt.setLong(9, product.getId());

            pstmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new RuntimeException("Lỗi JDBC khi cập nhật sản phẩm.", ex);
        }
    }
    
    // -----------------------------------------------------------------
    // ✅ Phương thức mới: TÌM THEO ID (findById) - Giữ nguyên logic
    // -----------------------------------------------------------------
    @Override
    public ProductEntity findById(Long id) {
        String sql = "SELECT * FROM mathang WHERE id = ?";
        ProductEntity product = null;

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Sử dụng hàm hỗ trợ ánh xạ
                product = mapRowToProduct(rs);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new RuntimeException("Lỗi JDBC khi tìm sản phẩm theo ID.", ex); 
        }
        return product;
    }
}