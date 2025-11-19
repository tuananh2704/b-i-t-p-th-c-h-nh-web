package com.javaweb2.demo.chinhanh.repository.entity;

import lombok.Data;

@Data
public class ChiNhanhEntity {
    private Long id;
    private String tenKho;      // ten_kho
    private String diaChi;
    
    // Khóa ngoại trỏ đến ID người dùng quản lý
    private Long quanLyId;      // quan_ly_id
    
    // Thông tin Join từ bảng users (KHÔNG có trong DB, chỉ dùng để chứa tên sau khi JOIN)
    private String quanLyTen;   // Tên người quản lý
}