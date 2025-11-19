package com.javaweb2.demo.chinhanh.service;

import com.javaweb2.demo.chinhanh.repository.entity.ChiNhanhEntity;
import com.javaweb2.demo.nhanvien.model.NhanVienDTO;
import com.javaweb2.demo.chinhanh.model.ChiNhanhDTO;
import java.util.List;



public interface ChiNhanhService {
    
    // 1. Lấy tất cả chi nhánh (dùng cho GET ALL)
    List<ChiNhanhDTO> findAll();

    // 2. Lấy chi nhánh theo ID (dùng cho GET by ID)
    ChiNhanhEntity findById(Long id); 

    // 3. Thêm/Cập nhật chi nhánh (dùng chung cho POST và PUT)
    ChiNhanhDTO save(ChiNhanhDTO chiNhanhDto);

    // 4. Xóa chi nhánh theo ID
    void delete(Long id);
    
    // ✅ PHƯƠNG THỨC MỚI: Lấy danh sách Quản lý có chức vụ phù hợp
    List<NhanVienDTO> getAvailableManagers();
}