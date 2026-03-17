package com.swp391.condocare_swp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Building")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Building {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(name = "total_floors", nullable = false)
    private Integer totalFloors;

    @Column(name = "total_apartments", nullable = false)
    private Integer totalApartments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private Staff manager;

    // --- PHẦN BỔ SUNG ---
    // Khai báo biến status để lưu vào Database
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, columnDefinition = "ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE'")
    private BuildingStatus status = BuildingStatus.ACTIVE;

    // Tự động gán giá trị mặc định nếu người dùng quên truyền vào khi tạo mới
    @PrePersist
    protected void onCreate() {
        if (this.status == null) {
            this.status = BuildingStatus.ACTIVE;
        }
    }

    // Định nghĩa Enum
    public enum BuildingStatus { ACTIVE, INACTIVE }
}