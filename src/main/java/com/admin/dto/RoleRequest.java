package com.admin.dto;

import com.admin.validator.ValidMenuIds;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
public class RoleRequest {

    @NotBlank(message = "Name is Required")
    private String name;

    private String description;

    @NotEmpty
    @ValidMenuIds
    private Set<UUID> menuIds;
}
