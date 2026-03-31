package com.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RoleResponse {
    private String name;
    private String description;
    private Long totalUsers;
    private List<String> menus;
}
