package com.swp391.condocare_swp.entity;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "Fees")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Fee {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FeeType type;

    @Column(nullable = false)
    private Float amount;

    @Column(name = "effective_from", nullable = false)
    private LocalDate effectiveFrom;

    @Column(name = "effective_to", nullable = false)
    private LocalDate effectiveTo;

    // ĐÃ XÓA TRƯỜNG STAFF (createBy)

    @PrePersist
    protected void onCreate() {
        if (this.id == null || this.id.isEmpty()) {
            String randomStr = UUID.randomUUID().toString().replace("-", "").substring(0, 7).toUpperCase();
            this.id = "FEE" + randomStr;
        }
    }

    public enum FeeType { SERVICE, PARKING, MANAGEMENT, OTHER }
}