package com.admin.repository;

import com.admin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

//    @Query(value = """
//    SELECT u.* FROM users u
//    LEFT JOIN user_roles ur ON u.id = ur.user_id
//    LEFT JOIN roles r ON r.id = ur.role_id
//    WHERE u.email = :email
//    """, nativeQuery = true)
//    Optional<User> findByEmailWithRoles(@Param("email") String email);

    @Query("""
    SELECT u FROM User u
    LEFT JOIN FETCH u.userRoles ur
    LEFT JOIN FETCH ur.role
    WHERE u.email = :email
""")
    Optional<User> findByEmailWithRoles(@Param("email") String email);

    Optional<User> findByEmail(String email);
}
