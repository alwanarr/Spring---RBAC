package com.admin.repository;

import com.admin.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MenuRepository extends JpaRepository<Menu, UUID> {
    @Query("""
    SELECT DISTINCT m
    FROM Menu m
    JOIN m.roleMenus rm
    JOIN rm.role r
    JOIN r.userRoles ur
    WHERE ur.user.id = :userId
""")
    List<ListMenu> findAllNames(UUID userId);
}
