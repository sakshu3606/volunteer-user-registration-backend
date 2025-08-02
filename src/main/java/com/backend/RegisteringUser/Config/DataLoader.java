package com.backend.RegisteringUser.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.backend.RegisteringUser.Entity.User;
import com.backend.RegisteringUser.Enum.Role;
import com.backend.RegisteringUser.Enum.UserType;
import com.backend.RegisteringUser.Repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        loadInitialData();
    }
    
    private void loadInitialData() {
        logger.info("Loading initial data...");
        
        // Create admin user if not exists
        if (!userRepository.existsByEmail("admin@example.com")) {
            User admin = new User();
            admin.setFullName("System Administrator");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhoneNumber("1234567890");
            admin.setUserType(UserType.VOLUNTEER);
            admin.setRole(Role.ADMIN);
            
            userRepository.save(admin);
            logger.info("Created admin user with email: admin@example.com and password: admin123");
        }
        
        // Create sample volunteer if not exists
        if (!userRepository.existsByEmail("volunteer@example.com")) {
            User volunteer = new User();
            volunteer.setFullName("John Volunteer");
            volunteer.setEmail("volunteer@example.com");
            volunteer.setPassword(passwordEncoder.encode("volunteer123"));
            volunteer.setPhoneNumber("9876543210");
            volunteer.setUserType(UserType.VOLUNTEER);
            volunteer.setRole(Role.USER);
            
            userRepository.save(volunteer);
            logger.info("Created sample volunteer user");
        }
        
        // Create sample intern if not exists
        if (!userRepository.existsByEmail("intern@example.com")) {
            User intern = new User();
            intern.setFullName("Jane Intern");
            intern.setEmail("intern@example.com");
            intern.setPassword(passwordEncoder.encode("intern123"));
            intern.setPhoneNumber("5555555555");
            intern.setUserType(UserType.INTERN);
            intern.setRole(Role.USER);
            
            userRepository.save(intern);
            logger.info("Created sample intern user");
        }
        
        logger.info("Initial data loading completed!");
    }
}
