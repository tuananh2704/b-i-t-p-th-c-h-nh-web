package com.javaweb2.demo.server;

import com.javaweb2.demo.model.productDTO;
import com.javaweb2.demo.repository.entity.ProductEntity; // Cần import Entity
import java.util.List;

public interface ProductService {
    
    // Phương thức cũ: Tìm kiếm/Lấy danh sách
    List<productDTO> findAll(String name, String category);
    
    // 1. ✅ PHƯƠNG THỨC MỚI: Tìm kiếm theo ID (trả về Entity)
    // Cần cho API GET by ID và để lấy dữ liệu gốc trước khi sửa.
    ProductEntity findById(Long id); 

    // 2. ✅ PHƯƠNG THỨC MỚI: Cập nhật sản phẩm
    // Nhận DTO từ Controller, trả về DTO đã được cập nhật.
    productDTO updateProduct(productDTO productDto); 
}