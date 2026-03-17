package com.swp391.condocare_swp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "meter_reading")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MeterReading {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    @Enumerated(EnumType.STRING)
    @Column(name = "meter_type", nullable = false)
    private MeterType meterType;

    @Column(nullable = false)
    private Integer month;

    @Column(nullable = false)
    private Integer year;

    @Column(name = "previous_index", nullable = false, precision = 19, scale = 0)
    private BigDecimal previousIndex;

    @Column(name = "current_index", nullable = false, precision = 19, scale = 0)
    private BigDecimal currentIndex;

    @Column(name = "total_amount", nullable = false)
    private Float totalAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recorded_by", nullable = false)
    private Staff recordedBy;

    @Column(name = "recorded_at", nullable = false, updatable = false)
    private LocalDateTime recordedAt;

    @PrePersist
    protected void onCreate() {
        if (recordedAt == null) recordedAt = LocalDateTime.now();
    }

    public enum MeterType { ELECTRIC, WATER }
}