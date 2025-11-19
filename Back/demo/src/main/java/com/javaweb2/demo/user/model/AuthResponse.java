package com.javaweb2.demo.user.model;

import lombok.Data;

/**
 * Lớp DTO dùng để trả về thông tin xác thực sau khi đăng nhập/đăng ký.
 * Sử dụng @Data của Lombok để tự động tạo getters, setters, toString, equals, và hashCode.
 */
@Data
public class AuthResponse {
    private String username;
    private String role;
    private String message;
}