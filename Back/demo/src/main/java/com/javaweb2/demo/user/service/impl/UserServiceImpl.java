package com.javaweb2.demo.user.service.impl;

import com.javaweb2.demo.user.repository.UserRepository;
import com.javaweb2.demo.user.service.UserService;
import com.javaweb2.demo.user.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserEntity registerNewUser(UserEntity newUser) {
        // Gán vai trò mặc định là 'customer' cho người dùng mới đăng ký
        newUser.setRole("customer"); 
        
        // Lưu ý: Trong ứng dụng thực tế, nên sử dụng PasswordEncoder để mã hóa mật khẩu trước khi lưu.
        userRepository.save(newUser); 
        return newUser; 
    }

    @Override
    public UserEntity login(String username, String rawPassword) {
        UserEntity user = userRepository.findByUsername(username); 

        if (user == null) {
            throw new RuntimeException("Tên đăng nhập không tồn tại.");
        }

        // Logic so sánh mật khẩu thô
        if (rawPassword.equals(user.getPassword())) { 
            // Khi trả về 'user', UserEntity.getRole() sẽ tự động ánh xạ 
            // các vai trò cũ như 'employee' thành 'admin' hoặc 'customer'.
            return user;
        } else {
            throw new RuntimeException("Mật khẩu không đúng.");
        }
    }
}