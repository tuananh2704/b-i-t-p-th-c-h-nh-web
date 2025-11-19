package com.javaweb2.demo.nhanvien.repository;

import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity; // Cần import Entity



import java.util.List;

public interface NhanVienRepository {
    
    // 1. Lấy tất cả nhân viên
    List<NhanVienEntity> findAll();

    // 2. Lấy nhân viên theo ID
    NhanVienEntity findById(Long id); 

    // 3. Thêm nhân viên mới (Insert)
    void save(NhanVienEntity nhanVien);

    // 4. Cập nhật thông tin nhân viên (Update)
    void update(NhanVienEntity nhanVien);

    // 5. Xóa nhân viên theo ID (Delete)
    void delete(Long id);
    
    // ✅ PHƯƠNG THỨC MỚI: Lấy nhân viên theo chức vụ
    List<NhanVienEntity> findByChucVu(String chucVu);
}