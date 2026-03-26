package com.admin.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_roles")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class UserRole {

    @EmbeddedId
    @EqualsAndHashCode.Include
    private UserRoleId id;


    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;


    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @PrePersist
    void onCreate() {
        this.assignedAt = LocalDateTime.now();
    }
}
