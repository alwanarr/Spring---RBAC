package com.admin.repository;

import com.admin.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoleRepository extends JpaRepository<Role, UUID> {

    @Query(value = "select id, name from roles", nativeQuery = true)
    List<RoleNameOnly> getRoleName();

    @Query(value = """
            select r.id::text as id, r.name as name, r.description as description, m.name as menus
            from roles      r
            join role_menus rm on rm.role_id = r.id
            join menus      m  on m.id = rm.menu_id
            """, nativeQuery = true)
    List<ListRole> findAllWithMenus();
}
