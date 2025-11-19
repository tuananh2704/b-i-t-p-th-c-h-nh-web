package com.javaweb2.demo.nhanvien.service.impl;

import com.javaweb2.demo.nhanvien.repository.NhanVienRepository;
import com.javaweb2.demo.nhanvien.service.NhanVienService; // Giả định Service Interface nằm ở đây
import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity;
import com.javaweb2.demo.nhanvien.model.NhanVienDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class NhanVienServiceImpl implements NhanVienService {

    @Autowired
    private NhanVienRepository nhanVienRepository;

    // --- Hàm hỗ trợ Ánh xạ Entity -> DTO ---
    private NhanVienDTO mapEntityToDto(NhanVienEntity entity) {
        NhanVienDTO dto = new NhanVienDTO();
        dto.setId(entity.getId());
        dto.setMaNv(entity.getMaNv());
        dto.setHoTen(entity.getHoTen());
        dto.setChucVu(entity.getChucVu());
        dto.setNgaySinh(entity.getNgaySinh());
        dto.setDiaChi(entity.getDiaChi());
        dto.setSdt(entity.getSdt());
        dto.setEmail(entity.getEmail());
        dto.setLuong(entity.getLuong());
        return dto;
    }
    
    // Hàm hỗ trợ Ánh xạ DTO -> Entity (Giữ nguyên)
    private NhanVienEntity mapDtoToEntity(NhanVienDTO dto) {
        NhanVienEntity entity = new NhanVienEntity();
        entity.setId(dto.getId());
        entity.setMaNv(dto.getMaNv());
        entity.setHoTen(dto.getHoTen());
        entity.setChucVu(dto.getChucVu());
        entity.setNgaySinh(dto.getNgaySinh());
        entity.setDiaChi(dto.getDiaChi());
        entity.setSdt(dto.getSdt());
        entity.setEmail(dto.getEmail());
        entity.setLuong(dto.getLuong());
        return entity;
    }

    // =================================================================
    // ✅ 1. Lấy tất cả nhân viên (findAll) - Giữ nguyên
    // =================================================================
    @Override
    public List<NhanVienDTO> findAll() {
        List<NhanVienEntity> entities = nhanVienRepository.findAll();
        return entities.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // =================================================================
    // ✅ 2. Lấy nhân viên theo ID (findById) - Giữ nguyên
    // =================================================================
    @Override
    public NhanVienEntity findById(Long id) {
        return nhanVienRepository.findById(id);
    }
    
    // =================================================================
    // ✅ 3. Thêm/Cập nhật nhân viên (save/update) - Giữ nguyên
    // =================================================================
    @Override
    public NhanVienDTO save(NhanVienDTO nhanVienDto) {
        NhanVienEntity entity = mapDtoToEntity(nhanVienDto);
        
        if (entity.getId() == null) {
             nhanVienRepository.save(entity);
        } else {
             nhanVienRepository.update(entity);
        }
        
        return mapEntityToDto(nhanVienRepository.findById(entity.getId()));
    }
    
    // =================================================================
    // ✅ 4. Xóa nhân viên theo ID (delete) - Giữ nguyên
    // =================================================================
    @Override
    public void delete(Long id) {
        nhanVienRepository.delete(id);
    }

    // =================================================================
    // ✅ 5. PHƯƠNG THỨC MỚI: Lấy danh sách Quản lý cho Dropdown
    // =================================================================
    @Override
    public List<NhanVienDTO> getAvailableManagers() {
        // Tên chức vụ cần lọc (dùng cho SQL LIKE)
        String role1 = "Quản lý";
        String role2 = "Trưởng phòng";
        
        // Gọi Repository để lọc theo hai chức vụ
        List<NhanVienEntity> managers = new ArrayList<>();
        
        // Lọc nhân viên theo các chức vụ đã xác định
        managers.addAll(nhanVienRepository.findByChucVu(role1));
        managers.addAll(nhanVienRepository.findByChucVu(role2));
        
        // Ánh xạ danh sách Entities đã lọc sang DTOs
        return managers.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }
}