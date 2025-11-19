package com.javaweb2.demo.chinhanh.model;

import lombok.Data;

@Data
public class ChiNhanhDTO {
    private Long id;
    private String tenKho;
    private String diaChi;
    
    // Khóa ngoại: ID người quản lý (Để gửi/nhận khi UPDATE)
    private Long quanLyId;
    
    // Trường được JOIN: Tên người quản lý (Để hiển thị ở Frontend)
    private String quanLyTen;
}