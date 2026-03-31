package com.admin.config;


import com.admin.entity.*;
import com.admin.repository.*;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final MenuRepository menuRepository;
    private final UserRoleRepository userRoleRepository;
    private final RoleMenuRepository roleMenuRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    @Transactional
    public void init() {

        System.out.println("user  : " + userRepository.count());
        if (userRepository.count() > 0) {
            return;
        }

        //ROLE
        Role adminRole = new Role();
        adminRole.setName("ADMIN");
        adminRole.setDescription("Administrator");

        Role userRole = new Role();
        userRole.setName("USER");
        userRole.setDescription("Standard User");

        roleRepository.saveAll(Set.of(adminRole, userRole));

        //User
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@gmail.com");
        admin.setIsActive(true);
        admin.setPassword(passwordEncoder.encode("admin123"));

        User user = new User();
        user.setUsername("user");
        user.setEmail("user@gmail.com");
        user.setIsActive(true);
        user.setPassword(passwordEncoder.encode("user123"));


        userRepository.saveAll(List.of(admin, user));

        //User Role
        UserRole ur1 = new UserRole();
        ur1.setUser(admin);
        ur1.setRole(adminRole);
        ur1.setId(new UserRoleId(admin.getId(), adminRole.getId()));

        UserRole ur2 = new UserRole();
        ur2.setUser(user);
        ur2.setRole(userRole);
        ur2.setId(new UserRoleId(user.getId(), userRole.getId()));


        userRoleRepository.saveAll(Set.of(ur1, ur2));


        // ======================
        // MENU
        // ======================
        Menu dashboard = new Menu();
        dashboard.setName("Dashboard");
        dashboard.setPath("/dashboard");

        Menu settings = new Menu();
        settings.setName("Settings");
        settings.setPath("/settings");

        Menu userManagement = new Menu();
        userManagement.setName("User Management");
        userManagement.setParent(settings);

        menuRepository.saveAll(List.of(dashboard, settings, userManagement));

        // ======================
        // ROLE MENU
        // ======================
        RoleMenu rm1 = new RoleMenu();
        rm1.setRole(adminRole);
        rm1.setMenu(dashboard);
        rm1.setId(new RoleMenuId(adminRole.getId(), dashboard.getId()));

        RoleMenu rm2 = new RoleMenu();
        rm2.setRole(adminRole);
        rm2.setMenu(settings);
        rm2.setId(new RoleMenuId(adminRole.getId(), settings.getId()));

        RoleMenu rm3 = new RoleMenu();
        rm3.setRole(userRole);
        rm3.setMenu(dashboard);
        rm3.setId(new RoleMenuId(userRole.getId(), dashboard.getId()));

        roleMenuRepository.saveAll(Set.of(rm1, rm2, rm3));

    }
}
