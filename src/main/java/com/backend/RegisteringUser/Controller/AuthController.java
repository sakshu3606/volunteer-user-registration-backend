package com.backend.RegisteringUser.Controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.RegisteringUser.DTO.ApiResponse;
import com.backend.RegisteringUser.DTO.JwtResponse;
import com.backend.RegisteringUser.DTO.LoginRequest;
import com.backend.RegisteringUser.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    
    @Autowired
    private AuthService authService;
    
    /**
     * User login endpoint
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> authenticateUser(
            @Valid @RequestBody LoginRequest loginRequest) {
        
        logger.info("Login attempt for user: {}", loginRequest.getEmail());
        
        try {
            JwtResponse jwtResponse = authService.authenticateUser(loginRequest);
            ApiResponse<JwtResponse> response = ApiResponse.success(
                "Login successful", jwtResponse);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Login failed for user: {}", loginRequest.getEmail(), e);
            ApiResponse<JwtResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    /**
     * Logout endpoint (client-side token removal)
     */
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logoutUser() {
        
        logger.info("User logout request");
        
        try {
            // In a stateless JWT setup, logout is typically handled client-side
            // by removing the token from storage
            ApiResponse<String> response = ApiResponse.success(
                "Logout successful. Please remove token from client storage.");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Logout process failed", e);
            ApiResponse<String> response = ApiResponse.error("Logout failed");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Validate token endpoint
     */
    @GetMapping("/validate")
    public ResponseEntity<ApiResponse<String>> validateToken() {
        
        try {
            // If this endpoint is reached, it means the token is valid
            // (due to security configuration)
            ApiResponse<String> response = ApiResponse.success("Token is valid");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Token validation failed", e);
            ApiResponse<String> response = ApiResponse.error("Token validation failed");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}
