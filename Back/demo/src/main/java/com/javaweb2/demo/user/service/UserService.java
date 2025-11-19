package com.javaweb2.demo.user.service;

import com.javaweb2.demo.user.entity.UserEntity;

/**
 * Interface định nghĩa các phương thức dịch vụ (business logic) liên quan đến người dùng.
 */
public interface UserService {
    
    /**
     * Đăng ký người dùng mới.
     * @param newUser Đối tượng UserEntity chứa thông tin người dùng mới.
     * @return UserEntity đã được lưu (bao gồm ID và Role mặc định).
     */
    UserEntity registerNewUser(UserEntity newUser);

    /**
     * Thực hiện xác thực đăng nhập.
     * @param username Tên đăng nhập.
     * @param rawPassword Mật khẩu thô (chưa mã hóa) từ client.
     * @return UserEntity nếu đăng nhập thành công.
     * @throws RuntimeException nếu tên đăng nhập không tồn tại hoặc mật khẩu sai.
     */
    UserEntity login(String username, String rawPassword);
}