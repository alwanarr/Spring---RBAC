package com.admin.repository;

import com.admin.entity.RoleMenu;
import com.admin.entity.RoleMenuId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoleMenuRepository extends JpaRepository<RoleMenu, RoleMenuId> {

    @Modifying
    @Query("DELETE FROM RoleMenu rm WHERE rm.role.id = :roleId")
    void deleteByRoleId(@Param("roleId") UUID roleId);

    @Query(value = """
            select m.* 
            from role_menus rm
            join roles       r on rm.role_id = r.id
            join menus       m on m.id = rm.menu_id
            where rm.role_id = :roleId
            """, nativeQuery = true)
    List<ListMenu> findByRoleId(@Param("roleId") UUID roleId);
}
