package com.admin.service;

import com.admin.dto.MenuRes;
import com.admin.dto.RoleRequest;
import com.admin.dto.RoleRes;
import com.admin.dto.RoleResponse;
import com.admin.entity.Menu;
import com.admin.entity.Role;
import com.admin.entity.RoleMenu;
import com.admin.entity.RoleMenuId;
import com.admin.repository.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class RoleService {

    private final MenuRepository menuRepository;

    private final RoleRepository roleRepository;

    private RoleMenuRepository roleMenuRepository;
    
    private UserRoleRepository userRoleRepository;



    @Transactional
    public Map<String, Object> addRole(RoleRequest roleReq) {
        Role role = new Role();
        role.setName(roleReq.getName());
        role.setDescription(roleReq.getDescription());
        Role roleSaved = roleRepository.save(role);

        Set<RoleMenu> roleMenus = new HashSet<>();
        Set<MenuRes> MenuResSet = new HashSet<>();


        List<Menu> allMenuById = menuRepository.findAllById(roleReq.getMenuIds());
        log.info("menus : {}", allMenuById);
        for (Menu m : allMenuById) {

            RoleMenuId id = new RoleMenuId();
            id.setRoleId(roleSaved.getId());
            id.setMenuId(m.getId());

            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setRole(roleSaved);
            roleMenu.setId(id);
            roleMenu.setMenu(m);
            roleMenus.add(roleMenu);

            MenuRes menuRes = new MenuRes();
            menuRes.setName(m.getName());
            menuRes.setPath(m.getPath());
            menuRes.setParent(m.getParent() == null ? null : m.getParent().getId());
            menuRes.setChild(m.getChildren());
            log.info("menuRes : {}", menuRes);
            MenuResSet.add(menuRes);
        }
        roleMenuRepository.saveAll(roleMenus);



        Map<String, Object> response  = new HashMap<>();
        response.put("success", true);
        response.put("role", roleSaved);
        response.put("menu", MenuResSet);
        return response;
    }


    @Transactional
    public Map<String, Object> updateRole(UUID roleId, RoleRequest roleReq) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        Set<MenuRes> MenuResSet = new HashSet<>();

        role.setName(roleReq.getName());
        role.setDescription(roleReq.getDescription());

        Role roleSaved = roleRepository.save(role);

        roleMenuRepository.deleteByRoleId(roleId);
        List<Menu> menus = menuRepository.findAllById(roleReq.getMenuIds());

        Set<RoleMenu> roleMenus = new HashSet<>();
        for (Menu m : menus) {

            RoleMenu roleMenu = new RoleMenu(role, m);

            roleMenus.add(roleMenu);

            MenuRes menuRes = new MenuRes();
            menuRes.setId(m.getId());
            menuRes.setName(m.getName());
            menuRes.setPath(m.getPath());
            menuRes.setParent(m.getParent() == null ? null : m.getParent().getId());
            if (m.getChildren() != null) {
                menuRes.setChild(m.getChildren());
            }
            MenuResSet.add(menuRes);
        }
        roleMenuRepository.saveAll(roleMenus);

        RoleRes roleRes = new RoleRes();
        roleRes.setId(roleSaved.getId());
        roleRes.setName(roleSaved.getName());
        roleRes.setDescription(roleSaved.getDescription());



        Map<String, Object> response  = new HashMap<>();
        response.put("success", true);
        response.put("role", roleRes);
        response.put("menu", MenuResSet);
        return response;
    }

    public Map<String, Object> detailRole(UUID roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        RoleRes roleRes = new RoleRes();
        roleRes.setId(role.getId());
        roleRes.setName(role.getName());
        roleRes.setDescription(role.getDescription());

        List<ListMenu> menus = roleMenuRepository.findByRoleId(role.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("role", roleRes);
        response.put("menus", menus);
        return response;
    }


    @Transactional
    public Map<String, Object> deleteRole(UUID roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        roleMenuRepository.deleteByRoleId(roleId);
        roleRepository.deleteById(roleId);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        return response;
    }

    public List<RoleNameOnly> getRoleName() {
        return roleRepository.getRoleName();
    }

    public List<RoleResponse> listRole() {
        List<ListRole> roles = roleRepository.findAllWithMenus();

        Map<UUID, Long> userCountMap = userRoleRepository.countUsersGroupByRole()
                .stream()
                .collect(Collectors.toMap(
                        row -> (UUID) row[0],
                        row -> (Long) row[1]
                ));


        return roles.stream().map(role -> {

            UUID roleId = UUID.fromString(role.getId());
            Long totalUsers = userCountMap.getOrDefault(roleId, 0L);



            return new RoleResponse(role.getName(),
                    role.getDescription(),
                    totalUsers,
                    role.getMenus()
            );
        }).toList();
    }
}
