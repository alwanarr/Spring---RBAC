package com.admin.dto;

import com.admin.repository.ListMenu;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String refreshToken;
    private List<ListMenu> menus;
}
