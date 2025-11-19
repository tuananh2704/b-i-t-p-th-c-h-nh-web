package com.javaweb2.demo.nhanvien.service;

import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity;
import com.javaweb2.demo.nhanvien.model.NhanVienDTO;
import java.util.List;



public interface NhanVienService {
    
    // 1. Lấy tất cả nhân viên
    List<NhanVienDTO> findAll();

    // 2. Lấy nhân viên theo ID
    NhanVienEntity findById(Long id); 

    // 3. Thêm/Cập nhật nhân viên (sử dụng DTO cho input/output)
    NhanVienDTO save(NhanVienDTO nhanVienDto);

    // 4. Xóa nhân viên theo ID
    void delete(Long id);
    
    // ✅ PHƯƠNG THỨC MỚI: Lấy danh sách nhân viên có chức vụ "Quản lý"
    List<NhanVienDTO> getAvailableManagers();
}