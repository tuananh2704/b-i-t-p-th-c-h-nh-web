package com.javaweb2.demo.chinhanh.repository;

import com.javaweb2.demo.chinhanh.repository.entity.ChiNhanhEntity;
import java.util.List;

public interface ChiNhanhRepository {
    
    // 1. Lấy tất cả chi nhánh kèm thông tin người quản lý (JOIN)
    List<ChiNhanhEntity> findAllWithManagerInfo(); 

    // 2. Lấy chi nhánh theo ID
    ChiNhanhEntity findById(Long id); 

    // 3. Thêm/Cập nhật chi nhánh (Dùng chung cho INSERT/UPDATE)
    void save(ChiNhanhEntity chiNhanh);

    // 4. Xóa chi nhánh theo ID
    void delete(Long id);
}