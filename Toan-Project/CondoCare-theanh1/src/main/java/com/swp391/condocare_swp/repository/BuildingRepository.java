package com.swp391.condocare_swp.repository;

import com.swp391.condocare_swp.entity.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuildingRepository extends JpaRepository<Building, String> {

    // 1. Dùng cho trang hiển thị danh sách có phân trang
    Page<Building> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    // 2. Dùng cho việc lấy danh sách thả xuống (Dropdown) không phân trang
    List<Building> findByNameContainingIgnoreCase(String keyword);
}