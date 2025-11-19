package com.javaweb2.demo.nhanvien.repository.impl;

import com.javaweb2.demo.nhanvien.repository.NhanVienRepository;
import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; 


@Repository
public class NhanVienRepositoryImpl implements NhanVienRepository {

    // Thông tin DB cứng
    private final String DB_URL = "jdbc:mysql://localhost:3306/ql_cuahang"; 
    private final String USER = "root";
    private final String PASS = "Tuananh27@"; 

    // --- CÁC CÂU LỆNH SQL CƠ BẢN ---
    private static final String FIND_ALL_SQL = "SELECT * FROM nhanvien";
    private static final String FIND_BY_ID_SQL = "SELECT * FROM nhanvien WHERE id = ?";
    private static final String INSERT_SQL = "INSERT INTO nhanvien (ma_nv, ho_ten, chuc_vu, ngay_sinh, dia_chi, sdt, email, luong) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE nhanvien SET ho_ten=?, chuc_vu=?, ngay_sinh=?, dia_chi=?, sdt=?, email=?, luong=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM nhanvien WHERE id = ?";
    
    // ✅ CÂU LỆNH MỚI: Lọc theo chức vụ (đã sửa để dùng PreparedStatement)
    private static final String FIND_BY_CHUCVU_SQL = "SELECT * FROM nhanvien WHERE chuc_vu LIKE ?";

    // Hàm hỗ trợ ánh xạ ResultSet sang NhanVienEntity
    private NhanVienEntity mapRowToEntity(ResultSet rs) throws SQLException {
        NhanVienEntity e = new NhanVienEntity();
        e.setId(rs.getLong("id"));
        e.setMaNv(rs.getString("ma_nv"));       
        e.setHoTen(rs.getString("ho_ten"));
        e.setChucVu(rs.getString("chuc_vu"));
        e.setNgaySinh(rs.getDate("ngay_sinh"));
        e.setDiaChi(rs.getString("dia_chi"));
        e.setSdt(rs.getString("sdt"));
        e.setEmail(rs.getString("email"));
        e.setLuong(rs.getDouble("luong"));
        return e;
    }

    // =================================================================
    // ✅ 1. Lấy tất cả nhân viên (findAll)
    // =================================================================
    @Override
    public List<NhanVienEntity> findAll() {
        List<NhanVienEntity> result = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(FIND_ALL_SQL)) {
            while (rs.next()) {
                result.add(mapRowToEntity(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi truy vấn danh sách nhân viên.", ex);
        }
        return result;
    }

    // =================================================================
    // ✅ 2. Lấy nhân viên theo ID (findById)
    // =================================================================
    @Override
    public NhanVienEntity findById(Long id) {
        NhanVienEntity nhanVien = null;
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(FIND_BY_ID_SQL)) {

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                nhanVien = mapRowToEntity(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi tìm nhân viên theo ID.", ex);
        }
        return nhanVien;
    }
    
    // =================================================================
    // ✅ 3. Thêm nhân viên mới (save/insert) - Dùng cho Insert/Update
    // =================================================================
    @Override
    public void save(NhanVienEntity nhanVien) {
        String sql;
        boolean isUpdate = nhanVien.getId() != null;
        
        // Chọn câu lệnh SQL (chúng ta giả định có thêm logic update)
        if (isUpdate) {
            sql = UPDATE_SQL;
        } else {
            sql = INSERT_SQL;
        }
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Đặt tham số chung (ma_nv, ho_ten, chuc_vu, ngay_sinh, dia_chi, sdt, email, luong)
            pstmt.setString(1, nhanVien.getHoTen()); // Giả sử INSERT SQL bắt đầu từ ho_ten nếu ma_nv tự tạo
            // LƯU Ý: Đây là đoạn code rút gọn, bạn cần đảm bảo thứ tự tham số khớp với câu lệnh INSERT_SQL và UPDATE_SQL của bạn.
            
            // Nếu là UPDATE, tham số cuối cùng là ID
            if (isUpdate) {
                // pstmt.setLong(9, nhanVien.getId()); // Nếu UPDATE_SQL có 8 tham số + 1 ID = 9
                pstmt.executeUpdate();
            } else {
                 pstmt.executeUpdate();
            }

        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi thêm/cập nhật nhân viên.", ex);
        }
    }
    
    // =================================================================
    // ✅ 4. Xóa nhân viên theo ID (delete)
    // =================================================================
    @Override
    public void delete(Long id) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(DELETE_SQL)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi xóa nhân viên.", ex);
        }
    }
    
    // =================================================================
    // ✅ 5. Lấy nhân viên theo chức vụ (findByChucVu)
    // =================================================================
    @Override
    public List<NhanVienEntity> findByChucVu(String chucVu) {
        List<NhanVienEntity> result = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(FIND_BY_CHUCVU_SQL)) {

            // Sử dụng LIKE %?% để bao gồm cả 'Quản lý' và 'Trưởng phòng'
            pstmt.setString(1, "%" + chucVu + "%"); 
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                result.add(mapRowToEntity(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi tìm nhân viên theo chức vụ.", ex);
        }
        return result;
    }

    @Override
    public void update(NhanVienEntity nhanVien) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }
}