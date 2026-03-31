package com.admin.dto;

import com.admin.entity.Menu;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
public class MenuRes {

    private String name;
    private String path;
    private UUID parent;
    private Set<Menu> child;
    private UUID id;
}
