package com.admin.controller;

import com.admin.dto.ApiResponse;
import com.admin.dto.RoleRequest;
import com.admin.dto.RoleResponse;
import com.admin.repository.RoleNameOnly;
import com.admin.service.RoleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping("/role")
    public ResponseEntity<?> addRole(@Valid @RequestBody RoleRequest role) {
        Map<String, Object> response = roleService.addRole(role);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", response, null));

    }
    @PutMapping("/role/{id}")
    public ResponseEntity<?> updateRole(@PathVariable UUID id, @Valid @RequestBody RoleRequest role) {
        Map<String, Object> response = roleService.updateRole(id, role);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", response, null));
    }

    @GetMapping("/role/{id}")
    public ResponseEntity<?> getRole(@PathVariable UUID id) {
        Map<String, Object> response = roleService.detailRole(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", response, null));
    }

    @DeleteMapping("/role/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable UUID id) {
        Map<String, Object> response = roleService.deleteRole(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "success", response, null));

    }

    @GetMapping("role-name")
    public ResponseEntity<?> getRoleName() {
        List<RoleNameOnly> roleName = roleService.getRoleName();
        return ResponseEntity.ok(new ApiResponse<>(true, "success", roleName, null));
    }

    @GetMapping("roles")
    public ResponseEntity<?> getRoles() {
        List<RoleResponse> responses = roleService.listRole();
        return ResponseEntity.ok(new ApiResponse<>(true, "success", responses, null));
    }
}

