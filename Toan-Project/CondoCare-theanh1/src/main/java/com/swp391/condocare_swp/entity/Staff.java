package com.swp391.condocare_swp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Staff")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Staff {
    @Id
    @Column(length = 10, nullable = false)
    private String id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column
    private String email;

    @Column(length = 20, nullable = false)
    private String phone;

    @Column(nullable = false)
    private String position;

    @Column(nullable = false)
    private String department;

    @Column
    private LocalDate dob;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "ENUM('M', 'F')")
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "ENUM('ACTIVE', 'RESIGNED', 'ON_LEAVE') DEFAULT 'ACTIVE'")
    private StaffStatus status = StaffStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @Column(name = "hired_at")
    private LocalDateTime hiredAt;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createAt;

    @Transient
    private String resetPasswordToken;

    @Transient
    private LocalDateTime resetPasswordTokenExpiry;

    @PrePersist
    protected void onCreate() {
        if (createAt == null) createAt = LocalDateTime.now();
        if (status == null) status = StaffStatus.ACTIVE;
    }

    public enum Gender { M, F }
    public enum StaffStatus { ACTIVE, RESIGNED, ON_LEAVE }
}