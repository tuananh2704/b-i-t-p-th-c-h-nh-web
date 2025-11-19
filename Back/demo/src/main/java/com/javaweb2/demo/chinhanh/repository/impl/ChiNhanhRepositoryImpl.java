package com.javaweb2.demo.chinhanh.repository.impl;

import com.javaweb2.demo.chinhanh.repository.ChiNhanhRepository;
import com.javaweb2.demo.chinhanh.repository.entity.ChiNhanhEntity;
import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ChiNhanhRepositoryImpl implements ChiNhanhRepository {

    // Thông tin DB cứng
    private final String DB_URL = "jdbc:mysql://localhost:3306/ql_cuahang"; 
    private final String USER = "root";
    private final String PASS = "Tuananh27@"; 
    
    // --- CÁC CÂU LỆNH SQL CƠ BẢN ---
    private static final String FIND_ALL_JOIN_SQL = 
        "SELECT c.*, nv.ho_ten AS quan_ly_ten FROM chinhanh c LEFT JOIN nhanvien nv ON c.quan_ly_id = nv.id";
    
    private static final String FIND_BY_ID_SQL = FIND_ALL_JOIN_SQL + " WHERE c.id = ?";
    private static final String INSERT_SQL = "INSERT INTO chinhanh (ten_kho, dia_chi, quan_ly_id) VALUES (?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE chinhanh SET ten_kho=?, dia_chi=?, quan_ly_id=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM chinhanh WHERE id = ?";
    
    private static final String FIND_MANAGERS_SQL = 
        "SELECT id, ho_ten FROM nhanvien WHERE chuc_vu LIKE '%Quản lý%' OR chuc_vu LIKE '%Trưởng phòng%'";


    // Hàm hỗ trợ ánh xạ ResultSet sang ChiNhanhEntity
    private ChiNhanhEntity mapRowToEntity(ResultSet rs) throws SQLException {
        ChiNhanhEntity e = new ChiNhanhEntity();
        e.setId(rs.getLong("id"));
        e.setTenKho(rs.getString("ten_kho"));
        e.setDiaChi(rs.getString("dia_chi"));
        e.setQuanLyId(rs.getLong("quan_ly_id"));
        e.setQuanLyTen(rs.getString("quan_ly_ten")); 
        return e;
    }
    
    // Hàm hỗ trợ ánh xạ ResultSet sang NhanVienEntity (cho dropdown)
    private NhanVienEntity mapRowToManager(ResultSet rs) throws SQLException {
        NhanVienEntity nv = new NhanVienEntity();
        nv.setId(rs.getLong("id"));
        nv.setHoTen(rs.getString("ho_ten"));
        return nv;
    }


    // =================================================================
    // ✅ 1. Lấy tất cả chi nhánh (findAllWithManagerInfo) - GIỮ NGUYÊN
    // =================================================================
    @Override
    public List<ChiNhanhEntity> findAllWithManagerInfo() {
        List<ChiNhanhEntity> result = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(FIND_ALL_JOIN_SQL)) { 

            while (rs.next()) {
                result.add(mapRowToEntity(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC ERROR: Lỗi truy vấn danh sách chi nhánh.", ex);
        }
        return result;
    }

    // =================================================================
    // ✅ 2. Lấy chi nhánh theo ID (findById) - GIỮ NGUYÊN
    // =================================================================
    @Override
    public ChiNhanhEntity findById(Long id) {
        ChiNhanhEntity chiNhanh = null;
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(FIND_BY_ID_SQL)) { 

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                chiNhanh = mapRowToEntity(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC ERROR: Lỗi tìm chi nhánh theo ID.", ex);
        }
        return chiNhanh;
    }

    // =================================================================
    // ✅ 3. Lấy danh sách quản lý (findAllManagers) - CHỨC NĂNG MỚI
    // =================================================================
    public List<NhanVienEntity> findAllManagers() { 
        List<NhanVienEntity> managers = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(FIND_MANAGERS_SQL)) { 

            while (rs.next()) {
                managers.add(mapRowToManager(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC ERROR: Lỗi truy vấn danh sách quản lý.", ex);
        }
        return managers;
    }


    // =================================================================
    // ✅ 4. Thêm/Cập nhật chi nhánh (Save) - LOGIC HOÀN THIỆN
    // =================================================================
    @Override
    public void save(ChiNhanhEntity chiNhanh) {
        String sql;
        boolean isUpdate = chiNhanh.getId() != null;
        
        if (isUpdate) {
            sql = UPDATE_SQL;
        } else {
            sql = INSERT_SQL;
        }
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Đặt tham số chung
            pstmt.setString(1, chiNhanh.getTenKho());
            pstmt.setString(2, chiNhanh.getDiaChi());
            pstmt.setObject(3, chiNhanh.getQuanLyId(), Types.BIGINT); // Dùng setObject cho phép null

            // Đặt ID cho UPDATE
            if (isUpdate) {
                pstmt.setLong(4, chiNhanh.getId());
            }

            pstmt.executeUpdate();

            // Lấy ID tự động tăng về (nếu là INSERT)
            if (!isUpdate) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    chiNhanh.setId(rs.getLong(1));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("JDBC ERROR: Lỗi thêm/cập nhật chi nhánh.", ex);
        }
    }

    // =================================================================
    // ✅ 5. Xóa chi nhánh theo ID (Delete) - LOGIC HOÀN THIỆN
    // =================================================================
    @Override
    public void delete(Long id) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(DELETE_SQL)) {

            pstmt.setLong(1, id);
            pstmt.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("JDBC ERROR: Lỗi xóa chi nhánh.", ex);
        }
    }
}