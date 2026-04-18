package com.predin.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "USERS")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator(name = "user_seq", sequenceName = "SEQ_USER_ID", allocationSize = 1)
    @Column(name = "USER_ID")
    private Long userId;
    @Column(name = "FULL_NAME", nullable = false, length = 100) private String fullName;
    @Column(name = "EMAIL", nullable = false, unique = true, length = 150) private String email;
    @Column(name = "PASSWORD", nullable = false, length = 255) private String password;
    @Column(name = "PHONE", length = 15) private String phone;
    @Column(name = "ROLE", nullable = false, length = 20) private String role;
    @Column(name = "CREATED_AT") private LocalDateTime createdAt;
    @Column(name = "IS_ACTIVE") private Integer isActive = 1;
    @PrePersist public void prePersist() { this.createdAt = LocalDateTime.now(); if (this.isActive == null) this.isActive = 1; }
}
