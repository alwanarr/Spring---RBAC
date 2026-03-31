package com.admin.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class RoleRes {
    private String name;
    private UUID id;
    private String description;
}
