package com.javaweb2.demo.user.model;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Email;

/**
 * Lớp DTO dùng để nhận dữ liệu đăng ký người dùng mới.
 * Chứa các trường thông tin và validation cơ bản.
 */
@Data
public class RegisterRequest {
    
    @NotBlank(message = "Tên đăng nhập không được để trống")
    private String username;
    
    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;
    
    private String fullName; // Không có ràng buộc NotBlank
    
    @Email(message = "Email không hợp lệ")
    private String email;
}