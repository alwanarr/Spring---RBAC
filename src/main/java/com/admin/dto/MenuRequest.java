package com.admin.dto;

import com.admin.validator.ValidMenuIds;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.UUID;

@Data
public class MenuRequest {

    @NotEmpty(message = "name is empty")
    private String name;
    @NotEmpty(message = "icon is empty")
    private String icon;
    @NotEmpty(message = "path is empty")
    private String path;
//    @ValidMenuIds
    private UUID parentMenu;
}
