package com.javaweb2.demo.model;

import lombok.Data;

@Data
public class productDTO {
    private Long id;
    private String maMatHang;
    private String tenMatHang;
    private String moTa;
    private String donViTinh;
    private Double donGia;
    private Integer soLuongTon;
    private String imageUrl;
    private String category;
}


