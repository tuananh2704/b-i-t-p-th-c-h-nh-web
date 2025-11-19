package com.javaweb2.demo.server.impl;

import com.javaweb2.demo.repository.ProductRepository;
import com.javaweb2.demo.repository.entity.ProductEntity;
import com.javaweb2.demo.model.productDTO;
import com.javaweb2.demo.server.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus; // Import HttpStatus cho trường hợp lỗi

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    // --- Phương thức cũ: findAll (GIỮ NGUYÊN) ---
    @Override
    public List<productDTO> findAll(String name, String category) {
        List<ProductEntity> entities = productRepository.findAll(name, category);
        List<productDTO> result = new ArrayList<>();

        for (ProductEntity e : entities) {
            result.add(mapEntityToDto(e));
        }
        return result;
    }
    
    // -----------------------------------------------------------------
    
    // ✅ 1. TRIỂN KHAI findById (Dùng cho API GET by ID và trước khi UPDATE)
    @Override
    public ProductEntity findById(Long id) {
        // Gọi phương thức findById từ Repository JDBC
        ProductEntity entity = productRepository.findById(id);
        
        if (entity == null) {
            // Tùy chọn: ném lỗi nếu không tìm thấy, để Controller trả về 404
            throw new RuntimeException("Không tìm thấy sản phẩm với ID: " + id);
        }
        return entity;
    }

    // ✅ 2. TRIỂN KHAI updateProduct (Xử lý logic UPDATE)
    @Override
    public productDTO updateProduct(productDTO productDto) {
        if (productDto.getId() == null) {
            throw new RuntimeException("ID sản phẩm không được để trống khi cập nhật.");
        }
        
        // Bước 1: Ánh xạ DTO sang Entity
        ProductEntity entity = mapDtoToEntity(productDto);
        
        // Bước 2: Gọi Repository để thực hiện UPDATE JDBC
        productRepository.update(entity);
        
        // Bước 3: Trả về DTO đã cập nhật
        return productDto;
    }

    // -----------------------------------------------------------------
    // ✅ HÀM HỖ TRỢ ÁNH XẠ (Mapping Helpers)
    // -----------------------------------------------------------------
    
    // Ánh xạ Entity -> DTO (Sử dụng cho findAll và findById)
    private productDTO mapEntityToDto(ProductEntity e) {
        productDTO dto = new productDTO();
        dto.setId(e.getId());
        dto.setMaMatHang(e.getMaMatHang());
        dto.setTenMatHang(e.getTenMatHang());
        dto.setMoTa(e.getMoTa());
        dto.setDonViTinh(e.getDonViTinh());
        dto.setDonGia(e.getDonGia());
        dto.setSoLuongTon(e.getSoLuongTon());
        dto.setImageUrl(e.getImageUrl());
        dto.setCategory(e.getCategory());
        return dto;
    }

    // Ánh xạ DTO -> Entity (Sử dụng cho updateProduct)
    private ProductEntity mapDtoToEntity(productDTO dto) {
        ProductEntity entity = new ProductEntity();
        entity.setId(dto.getId());
        entity.setMaMatHang(dto.getMaMatHang());
        entity.setTenMatHang(dto.getTenMatHang());
        entity.setMoTa(dto.getMoTa());
        entity.setDonViTinh(dto.getDonViTinh());
        entity.setDonGia(dto.getDonGia());
        entity.setSoLuongTon(dto.getSoLuongTon());
        entity.setImageUrl(dto.getImageUrl());
        entity.setCategory(dto.getCategory());
        return entity;
    }
}