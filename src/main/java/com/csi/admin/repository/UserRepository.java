package com.csi.admin.repository;

import com.csi.admin.model.User;
import com.csi.admin.model.User.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entity
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);

    /**
     * Find user by Firebase UID
     */
    Optional<User> findByFirebaseUid(String firebaseUid);

    /**
     * Check if email exists
     */
    boolean existsByEmail(String email);

    /**
     * Find all users by role
     */
    List<User> findByRole(UserRole role);

    /**
     * Count users by role
     */
    long countByRole(UserRole role);

    /**
     * Find all enabled users
     */
    List<User> findByEnabled(Boolean enabled);

    /**
     * Check if SUPER_ADMIN exists
     * Critical for bootstrap mode
     */
    boolean existsByRole(UserRole role);
}
