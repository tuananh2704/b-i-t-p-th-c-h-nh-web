package com.javaweb2.demo.user.repository.impl;

import com.javaweb2.demo.user.entity.UserEntity;
import com.javaweb2.demo.user.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.Optional; 

@Repository
public class UserRepositoryImpl implements UserRepository {

    // Thông tin DB cứng
    private final String DB_URL = "jdbc:mysql://localhost:3306/ql_cuahang"; 
    private final String USER = "root";
    private final String PASS = "Tuananh27@"; 
    
    private UserEntity mapRowToUser(ResultSet rs) throws SQLException {
        UserEntity user = new UserEntity();
        user.setId(rs.getLong("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setRole(rs.getString("role"));
        return user;
    }

    @Override
    public UserEntity findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapRowToUser(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi tìm kiếm user.", ex);
        }
        return null; 
    }
    
    @Override
    public void save(UserEntity user) {
        // SQL INSERT cơ bản
        String sql = "INSERT INTO users (username, password, full_name, email, role) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword()); 
            pstmt.setString(3, user.getFullName());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getRole());
            
            pstmt.executeUpdate();
            
        } catch (SQLException ex) {
            throw new RuntimeException("JDBC Error: Lỗi lưu user mới.", ex);
        }
    }
}