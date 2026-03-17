package com.swp391.condocare_swp.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "Unit_Price")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UnitPrice {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UnitType type;

    @Column(nullable = false)
    private Float amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "update_by", nullable = false)
    private Staff updateBy;

    @UpdateTimestamp
    @Column(name = "update_at", nullable = false)
    private LocalDateTime updateAt;

    public enum UnitType { ELECTRIC, WATER, SERVICE, PARKING, PENALTY }
}