package com.javaweb2.demo.nhanvien.repository.entity;

import lombok.Data; // Để tự động tạo Getter/Setter
import java.sql.Date; // Sử dụng java.sql.Date cho trường ngày_sinh

@Data
public class NhanVienEntity {
    private Long id;
    private String maNv;        // Ánh xạ tới cột ma_nv
    private String hoTen;       // Ánh xạ tới cột ho_ten
    private String chucVu;
    private Date ngaySinh;      // Ánh xạ tới cột ngay_sinh
    private String diaChi;
    private String sdt;
    private String email;
    private Double luong;       // Sử dụng Double cho kiểu DECIMAL trong DB
}