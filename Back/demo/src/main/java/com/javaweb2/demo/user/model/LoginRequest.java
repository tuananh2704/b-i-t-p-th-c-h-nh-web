package com.javaweb2.demo.user.model;

import lombok.Data;

/**
 * Lớp DTO dùng để nhận dữ liệu đăng nhập từ người dùng.
 * Chứa thông tin cần thiết để xác thực: username và password.
 * Sử dụng @Data của Lombok để tự động tạo getters, setters, toString, v.v.
 */
@Data
public class LoginRequest {
    private String username;
    private String password;
}