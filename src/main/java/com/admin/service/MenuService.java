package com.admin.service;

import com.admin.dto.MenuRequest;
import com.admin.dto.MenuResponse;
import com.admin.entity.Menu;
import com.admin.repository.ListMenu;
import com.admin.repository.MenuRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    public List<ListMenu> getAllMenuNames(UUID userId) {
       return menuRepository.findAllNames(userId);
    }


    public Page<MenuResponse> menus(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name"));

        // ✅ hanya root yang dipagination
        Page<Menu> rootMenus = menuRepository.findRootMenus(name, pageable);

        // ✅ ambil semua menu untuk build tree
        List<Menu> allMenus = menuRepository.findAllMenus();

        // map id → node
        Map<UUID, MenuResponse> map = new HashMap<>();

        for (Menu m : allMenus) {
            map.put(m.getId(), new MenuResponse(
                    m.getId(),
                    m.getName(),
                    m.getPath(),
                    m.getIcon()
            ));
        }

        // build tree
        for (Menu m : allMenus) {

            if (m.getParent() != null) {

                UUID parentId = m.getParent().getId();

                MenuResponse parent = map.get(parentId);
                MenuResponse child = map.get(m.getId());

                if (parent.getChildren() == null) {
                    parent.setChildren(new ArrayList<>());
                }

                parent.getChildren().add(child);
            }
        }

        // ambil hanya root sesuai pagination
        List<MenuResponse> result = rootMenus.getContent().stream()
                .map(root -> map.get(root.getId()))
                .toList();

        return new PageImpl<>(
                result,
                pageable,
                rootMenus.getTotalElements()
        );
    }

    public Menu save(MenuRequest req) {

        if (req.getName() == null || req.getName().isBlank()) {
            throw new RuntimeException("Menu name is required");
        }

        Menu menu = new Menu();
        menu.setName(req.getName());
        menu.setPath(req.getPath());
        menu.setIcon(req.getIcon());

        if (req.getParentMenu() != null) {
            Menu parent = menuRepository.findById(req.getParentMenu())
                    .orElseThrow(() -> new RuntimeException("Parent menu not found"));

            menu.setParent(parent);
        }

        return menuRepository.save(menu);
    }

    public Menu update(UUID id, MenuRequest req) {

        Menu menu = menuRepository.findById(id).orElseThrow();

        menu.setName(req.getName());
        menu.setIcon(req.getIcon());
        menu.setPath(req.getPath());

        if (req.getParentMenu() == null) {
            menu.setParent(null);
        } else {

            if (req.getParentMenu().equals(id)) {
                throw new RuntimeException("Invalid parent");
            }

            Menu parent = menuRepository.findById(req.getParentMenu()).orElseThrow();

            if (isDescendant(menu, parent)) {
                throw new RuntimeException("Circular reference");
            }

            menu.setParent(parent);
        }

        return menuRepository.save(menu);
    }

    private boolean isDescendant(Menu menu, Menu parent) {

        Menu current = parent;

        while (current != null) {
            if (current.getId().equals(menu.getId())) {
                return true;
            }
            current = current.getParent();
        }

        return false;
    }

    public void delete(UUID id) {
        menuRepository.deleteById(id);
    }
}
