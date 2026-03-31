package com.admin.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
public class MenuResponse {

    private UUID id;
    private String name;
    private String path;
    private String icon;
    private List<MenuResponse> children;

    public MenuResponse(UUID id, String name, String path, String icon) {
        this.id = id;
        this.name = name;
        this.path = path;
        this.icon = icon;
    }

    public void setChildren(List<MenuResponse> children) {
        this.children = children;
    }
}
