package com.javaweb2.demo.user.entity;

import lombok.Data;
import java.util.Date;

@Data
public class UserEntity {
    private Long id;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String role; // Lưu Role dưới dạng chuỗi (ví dụ: "ADMIN", "CUSTOMER", "EMPLOYEE" cũ)

    /**
     * Ghi đè phương thức getRole() để xử lý ánh xạ vai trò.
     * Đảm bảo không bao giờ trả về 'employee' trong logic ứng dụng.
     */
    public String getRole() {
        // 1. Kiểm tra nếu vai trò là "employee" (hoặc "EMPLOYEE")
        // Giả sử vai trò "employee" cũ được nâng cấp thành "admin"
        if ("employee".equalsIgnoreCase(this.role)) {
            return "admin";
        }

        // 2. Xử lý trường hợp giá trị role trong DB bị null hoặc rỗng
        if (this.role == null || this.role.trim().isEmpty()) {
            return "customer"; // Gán mặc định là "customer" cho an toàn
        }
        
        // 3. Trả về vai trò đã được thiết lập (admin, customer)
        return this.role.toLowerCase(); // Trả về dạng chữ thường để nhất quán (tùy chọn)
    }
}