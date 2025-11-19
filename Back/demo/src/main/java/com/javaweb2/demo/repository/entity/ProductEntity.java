package com.javaweb2.demo.repository.entity;

import lombok.Data;

@Data
public class ProductEntity {
    private Long id;
    private String maMatHang;
    private String tenMatHang;
    private String moTa;
    private String donViTinh;
    private Double donGia;
    private int soLuongTon;
    private String imageUrl;
    private String category;
}
