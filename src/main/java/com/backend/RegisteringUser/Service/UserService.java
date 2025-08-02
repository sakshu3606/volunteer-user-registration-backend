package com.backend.RegisteringUser.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.RegisteringUser.DTO.UserRegistrationRequest;
import com.backend.RegisteringUser.DTO.UserResponse;
import com.backend.RegisteringUser.Entity.User;
import com.backend.RegisteringUser.Enum.Role;
import com.backend.RegisteringUser.Enum.UserType;
import com.backend.RegisteringUser.Exception.ResourceAlreadyExistsException;
import com.backend.RegisteringUser.Exception.ResourceNotFoundException;
import com.backend.RegisteringUser.Repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Register a new user (volunteer or intern)
     */
    public UserResponse registerUser(UserRegistrationRequest request) {
        logger.info("Attempting to register user with email: {}", request.getEmail());
        
        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            logger.warn("Registration failed - user already exists with email: {}", request.getEmail());
            throw new ResourceAlreadyExistsException("User already exists with email: " + request.getEmail());
        }
        
        // Create new user
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setUserType(request.getUserType());
        user.setRole(Role.USER);
        
        // Save user
        User savedUser = userRepository.save(user);
        logger.info("User registered successfully with ID: {} and email: {}", savedUser.getId(), savedUser.getEmail());
        
        return UserResponse.fromUser(savedUser);
    }
    
    /**
     * Get all registered users (admin only)
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        logger.info("Fetching all users");
        List<User> users = userRepository.findAllByOrderByCreatedAtDesc();
        logger.info("Found {} users", users.size());
        
        return users.stream()
                   .map(UserResponse::fromUser)
                   .collect(Collectors.toList());
    }
    
    /**
     * Get users by type
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByType(UserType userType) {
        logger.info("Fetching users by type: {}", userType);
        List<User> users = userRepository.findByUserTypeOrderByCreatedAtDesc(userType);
        logger.info("Found {} users of type {}", users.size(), userType);
        
        return users.stream()
                   .map(UserResponse::fromUser)
                   .collect(Collectors.toList());
    }
    
    /**
     * Get user by ID
     */
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        logger.info("Fetching user by ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        
        return UserResponse.fromUser(user);
    }
    
    /**
     * Get user by email
     */
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        logger.info("Fetching user by email: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        
        return UserResponse.fromUser(user);
    }
    
    /**
     * Search users by name or email
     */
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsers(String searchTerm) {
        logger.info("Searching users with term: {}", searchTerm);
        List<User> users = userRepository.searchByNameOrEmail(searchTerm);
        logger.info("Found {} users matching search term", users.size());
        
        return users.stream()
                   .map(UserResponse::fromUser)
                   .collect(Collectors.toList());
    }
    
    /**
     * Get user count by type
     */
    @Transactional(readOnly = true)
    public long getUserCountByType(UserType userType) {
        logger.info("Getting user count for type: {}", userType);
        long count = userRepository.countByUserType(userType);
        logger.info("Found {} users of type {}", count, userType);
        return count;
    }
    
    /**
     * Get total user count
     */
    @Transactional(readOnly = true)
    public long getTotalUserCount() {
        logger.info("Getting total user count");
        long count = userRepository.count();
        logger.info("Total users: {}", count);
        return count;
    }
    
    /**
     * Check if user exists by email
     */
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    /**
     * Update user role (admin functionality)
     */
    public UserResponse updateUserRole(Long userId, Role newRole) {
        logger.info("Updating role for user ID: {} to {}", userId, newRole);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        
        user.setRole(newRole);
        User updatedUser = userRepository.save(user);
        
        logger.info("Role updated successfully for user: {}", updatedUser.getEmail());
        return UserResponse.fromUser(updatedUser);
    }
}