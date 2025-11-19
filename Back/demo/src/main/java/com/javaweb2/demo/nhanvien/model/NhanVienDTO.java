package com.javaweb2.demo.nhanvien.model;

import lombok.Data;
import java.sql.Date; // Sử dụng java.sql.Date cho trường ngày_sinh

@Data
public class NhanVienDTO {
    private Long id;
    private String maNv;        // Mã nhân viên
    private String hoTen;       // Họ và tên
    private String chucVu;      // Chức vụ
    private Date ngaySinh;      // Ngày sinh
    private String diaChi;
    private String sdt;
    private String email;
    private Double luong;       // Lương
}