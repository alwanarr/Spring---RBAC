package com.admin.repository;

import com.admin.entity.Menu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Query(
            """
                SELECT m FROM Menu m
                WHERE (:name IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%')))        
            """
    )
    Page<Menu> findAllWithFilter(@Param("name") String name, Pageable pageable);

    @Query("""
    SELECT m FROM Menu m
    WHERE m.parent IS NULL
    AND (:name IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%')))
""")
    Page<Menu> findRootMenus(@Param("name") String name, Pageable pageable);

    @Query("SELECT m FROM Menu m")
    List<Menu> findAllMenus();
}
