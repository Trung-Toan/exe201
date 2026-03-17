package com.swp391.condocare_swp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Residents")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Residents {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResidentType type;

    @Column
    private LocalDate dob;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(name = "id_number", length = 12, nullable = false)
    private String idNumber;

    @Column(length = 20, nullable = false)
    private String phone;

    @Column
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE'")
    private ResidentStatus status = ResidentStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    @Column(name = "temp_residence")
    private String tempResidence;

    @Column(name = "temp_absence")
    private String tempAbsence;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createAt;

    @PrePersist
    protected void onCreate() {
        if (createAt == null) createAt = LocalDateTime.now();
        if (status == null) status = ResidentStatus.ACTIVE;
    }

    public enum ResidentType { OWNER, TENANT, GUEST }
    public enum Gender { M, F }
    public enum ResidentStatus { ACTIVE, INACTIVE }
}