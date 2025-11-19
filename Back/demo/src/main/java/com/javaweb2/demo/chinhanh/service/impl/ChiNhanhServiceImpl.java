package com.javaweb2.demo.chinhanh.service.impl;

import com.javaweb2.demo.chinhanh.repository.ChiNhanhRepository;
import com.javaweb2.demo.chinhanh.service.ChiNhanhService;
import com.javaweb2.demo.chinhanh.repository.entity.ChiNhanhEntity;
import com.javaweb2.demo.chinhanh.model.ChiNhanhDTO;
import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity; // ✅ Import NhanVienEntity
import com.javaweb2.demo.nhanvien.repository.NhanVienRepository; // ✅ Import NhanVienRepository
import com.javaweb2.demo.nhanvien.model.NhanVienDTO; // ✅ Import NhanVienDTO

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChiNhanhServiceImpl implements ChiNhanhService {

    @Autowired
    private ChiNhanhRepository chiNhanhRepository;
    
    // ✅ TIÊM REPOSITORY NHÂN VIÊN ĐỂ LỌC QUẢN LÝ
    @Autowired
    private NhanVienRepository nhanVienRepository; 

    // --- Hàm hỗ trợ Ánh xạ Entity <-> DTO (ChiNhanh) ---
    private ChiNhanhDTO mapEntityToDto(ChiNhanhEntity entity) {
        ChiNhanhDTO dto = new ChiNhanhDTO();
        dto.setId(entity.getId());
        dto.setTenKho(entity.getTenKho());
        dto.setDiaChi(entity.getDiaChi());
        dto.setQuanLyId(entity.getQuanLyId());
        dto.setQuanLyTen(entity.getQuanLyTen());
        return dto;
    }
    
    private ChiNhanhEntity mapDtoToEntity(ChiNhanhDTO dto) {
        ChiNhanhEntity entity = new ChiNhanhEntity();
        entity.setId(dto.getId());
        entity.setTenKho(dto.getTenKho());
        entity.setDiaChi(dto.getDiaChi());
        entity.setQuanLyId(dto.getQuanLyId());
        return entity;
    }
    
    // 🆕 Hàm hỗ trợ Ánh xạ Entity -> DTO (NhanVien)
    private NhanVienDTO mapNhanVienEntityToDto(NhanVienEntity entity) {
        NhanVienDTO dto = new NhanVienDTO();
        dto.setId(entity.getId());
        dto.setHoTen(entity.getHoTen());
        return dto;
    }

    // =================================================================
    // ✅ 1. Lấy tất cả chi nhánh (findAll) - Giữ nguyên
    // =================================================================
    @Override
    public List<ChiNhanhDTO> findAll() {
        List<ChiNhanhEntity> entities = chiNhanhRepository.findAllWithManagerInfo();
        return entities.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // ... (Các hàm findById, save, delete giữ nguyên) ...

    // =================================================================
    // ✅ 5. PHƯƠNG THỨC MỚI: Lấy danh sách Quản lý cho Dropdown
    // =================================================================
    @Override
    public List<NhanVienDTO> getAvailableManagers() {
        String role1 = "Quản lý";
        String role2 = "Trưởng phòng";
        
        // Gọi Repository Nhân Viên để lọc theo chức vụ (Cần sửa findByChucVu trong NhanVienRepository)
        List<NhanVienEntity> managers = new ArrayList<>();
        
        // Lọc nhân viên theo các chức vụ đã xác định
        managers.addAll(nhanVienRepository.findByChucVu(role1));
        managers.addAll(nhanVienRepository.findByChucVu(role2));
        
        // Ánh xạ danh sách Entities đã lọc sang DTOs
        return managers.stream()
                .map(this::mapNhanVienEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ChiNhanhEntity findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public ChiNhanhDTO save(ChiNhanhDTO chiNhanhDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }
}