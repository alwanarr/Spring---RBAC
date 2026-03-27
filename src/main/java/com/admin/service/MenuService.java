package com.admin.service;

import com.admin.repository.ListMenu;
import com.admin.repository.MenuRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    public List<ListMenu> getAllMenuNames(UUID userId) {
       return menuRepository.findAllNames(userId);
    }
}
