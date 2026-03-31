package com.admin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "role_menus")
@Setter
@Getter
public class RoleMenu {

    @EmbeddedId
    private RoleMenuId id;

    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne
    @MapsId("menuId")
    @JoinColumn(name = "menu_id")
    private Menu menu;

    public RoleMenu() {
    }

    public RoleMenu(Role role, Menu menu) {
        this.role = role;
        this.menu = menu;
        this.id = new RoleMenuId(role.getId(), menu.getId());
    }


}
