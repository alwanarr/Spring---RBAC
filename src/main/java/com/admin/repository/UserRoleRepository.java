package com.admin.repository;

import com.admin.entity.UserRole;
import com.admin.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {

    @Query("""
        SELECT ur.role.id, COUNT(ur)
        FROM UserRole ur
        GROUP BY ur.role.id
    """)
    List<Object[]> countUsersGroupByRole();
}
