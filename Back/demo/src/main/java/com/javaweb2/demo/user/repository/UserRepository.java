package com.javaweb2.demo.user.repository;

import com.javaweb2.demo.user.entity.UserEntity;

// Import List không cần thiết ở đây, nhưng tôi sẽ giữ lại nếu bạn có ý định dùng sau này.
import java.util.List; 
import java.util.Optional; // Nên dùng Optional theo chuẩn hiện đại

public interface UserRepository {
    
    /**
     * Tìm kiếm một UserEntity dựa trên username.
     * Trả về UserEntity nếu tìm thấy, hoặc null nếu không tìm thấy (theo implementation hiện tại).
     *
     * Gợi ý: Nên thay đổi thành Optional<UserEntity> findByUsername(String username);
     * để xử lý trường hợp không tìm thấy dữ liệu an toàn hơn.
     */
    UserEntity findByUsername(String username); 

    /**
     * Lưu một UserEntity mới vào cơ sở dữ liệu.
     * Được sử dụng cho chức năng đăng ký (register).
     */
    void save(UserEntity user); 
}