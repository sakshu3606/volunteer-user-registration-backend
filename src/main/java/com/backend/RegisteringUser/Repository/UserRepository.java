package com.backend.RegisteringUser.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.backend.RegisteringUser.Entity.User;
import com.backend.RegisteringUser.Enum.UserType;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Check if user exists by email
     */
    boolean existsByEmail(String email);
    
    /**
     * Find users by user type
     */
    List<User> findByUserType(UserType userType);
    
    /**
     * Find users by user type ordered by creation date
     */
    List<User> findByUserTypeOrderByCreatedAtDesc(UserType userType);
    
    /**
     * Get count of users by type
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.userType = :userType")
    long countByUserType(@Param("userType") UserType userType);
    
    /**
     * Find all users ordered by creation date (newest first)
     */
    List<User> findAllByOrderByCreatedAtDesc();
    
    /**
     * Search users by name or email
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(u.email) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<User> searchByNameOrEmail(@Param("searchTerm") String searchTerm);
}
