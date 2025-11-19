package com.javaweb2.demo.user.api;

import com.javaweb2.demo.user.entity.UserEntity;
import com.javaweb2.demo.user.model.AuthResponse;
import com.javaweb2.demo.user.model.LoginRequest;
import com.javaweb2.demo.user.service.UserService;
import com.javaweb2.demo.user.model.RegisterRequest; // Cần tạo file này
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/auth") 
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        try {
            UserEntity user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            
            AuthResponse response = new AuthResponse();
            response.setUsername(user.getUsername());
            response.setRole(user.getRole());
            response.setMessage("Đăng nhập thành công.");

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
    
    // API Đăng ký (Register)
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        try {
            UserEntity newUser = new UserEntity();
            newUser.setUsername(request.getUsername());
            newUser.setPassword(request.getPassword());
            newUser.setFullName(request.getFullName());
            newUser.setEmail(request.getEmail());
            
            UserEntity registeredUser = userService.registerNewUser(newUser);
            
            AuthResponse response = new AuthResponse();
            response.setUsername(registeredUser.getUsername());
            response.setMessage("Đăng ký tài khoản thành công!");

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}