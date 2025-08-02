package com.backend.RegisteringUser.Controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.backend.RegisteringUser.DTO.ApiResponse;
import com.backend.RegisteringUser.DTO.UserRegistrationRequest;
import com.backend.RegisteringUser.DTO.UserResponse;
import com.backend.RegisteringUser.Enum.UserType;
import com.backend.RegisteringUser.Service.UserService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    @Autowired
    private UserService userService;
    
    /**
     * Register a new user (public endpoint)
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {
        
        logger.info("Received user registration request for email: {}", request.getEmail());
        
        try {
            UserResponse userResponse = userService.registerUser(request);
            ApiResponse<UserResponse> response = ApiResponse.success(
                "User registered successfully", userResponse);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            logger.error("User registration failed", e);
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    /**
     * Get all users (admin only)
     */
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        
        logger.info("Fetching all users");
        
        try {
            List<UserResponse> users = userService.getAllUsers();
            ApiResponse<List<UserResponse>> response = ApiResponse.success(
                "Users retrieved successfully", users);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to fetch users", e);
            ApiResponse<List<UserResponse>> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Get users by type (admin only)
     */
    @GetMapping("/type/{userType}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsersByType(
            @PathVariable UserType userType) {
        
        logger.info("Fetching users by type: {}", userType);
        
        try {
            List<UserResponse> users = userService.getUsersByType(userType);
            ApiResponse<List<UserResponse>> response = ApiResponse.success(
                "Users retrieved successfully", users);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to fetch users by type", e);
            ApiResponse<List<UserResponse>> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Get user by ID (admin only)
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        
        logger.info("Fetching user by ID: {}", id);
        
        try {
            UserResponse user = userService.getUserById(id);
            ApiResponse<UserResponse> response = ApiResponse.success(
                "User retrieved successfully", user);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to fetch user by ID", e);
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    /**
     * Search users (admin only)
     */
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> searchUsers(
            @RequestParam String searchTerm) {
        
        logger.info("Searching users with term: {}", searchTerm);
        
        try {
            List<UserResponse> users = userService.searchUsers(searchTerm);
            ApiResponse<List<UserResponse>> response = ApiResponse.success(
                "Search completed successfully", users);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Search failed", e);
            ApiResponse<List<UserResponse>> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Get user statistics (admin only)
     */
    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUserStats() {
        
        logger.info("Fetching user statistics");
        
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalUsers", userService.getTotalUserCount());
            stats.put("volunteers", userService.getUserCountByType(UserType.VOLUNTEER));
            stats.put("interns", userService.getUserCountByType(UserType.INTERN));
            
            ApiResponse<Map<String, Object>> response = ApiResponse.success(
                "Statistics retrieved successfully", stats);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to fetch statistics", e);
            ApiResponse<Map<String, Object>> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Check if email exists (public endpoint for form validation)
     */
    @GetMapping("/check-email")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkEmailExists(
            @RequestParam String email) {
        
        try {
            boolean exists = userService.existsByEmail(email);
            Map<String, Boolean> result = new HashMap<>();
            result.put("exists", exists);
            
            ApiResponse<Map<String, Boolean>> response = ApiResponse.success(
                "Email check completed", result);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Email check failed", e);
            ApiResponse<Map<String, Boolean>> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
