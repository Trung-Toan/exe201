package com.swp391.condocare_swp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Apartment")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Apartment {
    @Id
    @Column(length = 20, nullable = false)
    private String id;

    @Column(length = 4, nullable = false)
    private String number;

    @Column(nullable = false)
    private Integer floor;

    @Column(nullable = false)
    private Float area;

    @Column(name = "sale_price")
    private Float salePrice;

    @Column(name = "rent_price")
    private Float rentPrice;

    // Thêm field này vào trong class Apartment
    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Fee> fees = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    @JsonIgnore
    private Building building;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('EMPTY', 'OCCUPIED', 'MAINTENANCE') DEFAULT 'EMPTY'")
    private ApartmentStatus status = ApartmentStatus.EMPTY;

    @Enumerated(EnumType.STRING)
    @Column(name = "rental_status", columnDefinition = "ENUM('AVAILABLE', 'RENTED', 'OWNER') DEFAULT 'AVAILABLE'")
    private RentalStatus rentalStatus = RentalStatus.AVAILABLE;

    @Column
    private String images;

    @Column
    private String description;

    @Column(name = "total_resident", columnDefinition = "INT DEFAULT 0")
    private Integer totalResident = 0;

    @Column(name = "total_vehicle", columnDefinition = "INT DEFAULT 0")
    private Integer totalVehicle = 0;

    @PrePersist
    protected void onCreate() {
        if (this.id == null || this.id.isEmpty()) {
            String bId = (this.building != null && this.building.getId() != null) ? this.building.getId() : "UNK";
            this.id = bId + this.floor + this.number;
        }
        if (status == null) status = ApartmentStatus.EMPTY;
        if (rentalStatus == null) rentalStatus = RentalStatus.AVAILABLE;
    }

    public enum ApartmentStatus { EMPTY, OCCUPIED, MAINTENANCE }
    public enum RentalStatus { AVAILABLE, RENTED, OWNER }
}