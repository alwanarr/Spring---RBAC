package com.admin.entity;

import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class RoleMenuId implements Serializable {

    @EqualsAndHashCode.Include
    private UUID roleId;
    @EqualsAndHashCode.Include
    private UUID menuId;

    public RoleMenuId() {
    }

    public RoleMenuId(UUID roleId, UUID menuId) {
        this.roleId = roleId;
        this.menuId = menuId;
    }
}
