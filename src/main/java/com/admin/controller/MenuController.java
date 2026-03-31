package com.admin.controller;

import com.admin.dto.ApiResponse;
import com.admin.dto.MenuRequest;
import com.admin.dto.MenuResponse;
import com.admin.dto.PageResponse;
import com.admin.entity.Menu;
import com.admin.service.MenuService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @GetMapping("/menus")
    public ResponseEntity<?> getMenus(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Page<MenuResponse> result = menuService.menus(name, page, size);

        PageResponse<MenuResponse> pageResponse = new PageResponse<>();
        pageResponse.setContent(result.getContent());
        pageResponse.setTotalElements(result.getTotalElements());
        pageResponse.setTotalPages(result.getTotalPages());
        pageResponse.setPage(page);
        pageResponse.setSize(size);

        return ResponseEntity.ok(new ApiResponse<>(true, "success", pageResponse, null));
    }

    @PutMapping("/menu/{id}")
    public ResponseEntity<?> update(@PathVariable("id") UUID id, @RequestBody MenuRequest menuReq) {
        Menu update = menuService.update(id, menuReq);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", update, null));
    }

    @PostMapping("/menu")
    public ResponseEntity<?> create(@Valid @RequestBody MenuRequest menuReq) {
        Menu save = menuService.save(menuReq);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", save, null));
    }

    @DeleteMapping("/menu/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") UUID id) {
        menuService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", null, null));
    }
}
