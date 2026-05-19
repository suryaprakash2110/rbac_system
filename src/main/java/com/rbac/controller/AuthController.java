package com.rbac.controller;

import com.rbac.config.JwtUtil;
import com.rbac.dto.ApiResponse;
import com.rbac.dto.AuthRequest;
import com.rbac.dto.AuthResponse;
import com.rbac.entity.User;
import com.rbac.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ApiResponse login(@RequestBody AuthRequest authRequest) {
        try {
            User user = userRepository.findByUsername(authRequest.getUsername()).orElse(null);
            
            if (user == null) {
                return new ApiResponse(false, "User not found: " + authRequest.getUsername(), null);
            }
            
            if (!user.getPassword().equals(authRequest.getPassword())) {
                return new ApiResponse(false, "Wrong password", null);
            }
            
            String token = jwtUtil.generateToken(
                new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    java.util.Collections.emptyList()
                )
            );
            
            return new ApiResponse(true, "Login successful", new AuthResponse(token, user.getUsername(), user.getEmail()));
            
        } catch (Exception e) {
            return new ApiResponse(false, "Error: " + e.getMessage(), null);
        }
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @PostMapping("/setup")
    public String setup() {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@test.com");
            admin.setPassword("password123");
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEnabled(true);
            userRepository.save(admin);
            return "Admin created! Username: admin, Password: password123";
        }
        return "Users already exist. Count: " + userRepository.count();
    }
    
    // ADD THIS METHOD:
    @PostMapping("/init-db")
    public String initDatabase() {
        try {
            // Clear existing
            userRepository.deleteAll();
            
            // Create User 1
            User user1 = new User();
            user1.setUsername("surya");
            user1.setEmail("surya@rbac.com");
            user1.setPassword("password123");
            user1.setFirstName("Surya");
            user1.setLastName("Prakash");
            user1.setEnabled(true);
            userRepository.save(user1);
            
            // Create User 2
            User user2 = new User();
            user2.setUsername("manoj.doe");
            user2.setEmail("manoj@example.com");
            user2.setPassword("password123");
            user2.setFirstName("Manoj");
            user2.setLastName("Doe");
            user2.setEnabled(true);
            userRepository.save(user2);
            
            // Create User 3
            User user3 = new User();
            user3.setUsername("priya.smith");
            user3.setEmail("priya@example.com");
            user3.setPassword("password123");
            user3.setFirstName("Priya");
            user3.setLastName("Smith");
            user3.setEnabled(true);
            userRepository.save(user3);
            
            return "✅ Database initialized! Total users: " + userRepository.count();
            
        } catch (Exception e) {
            return "❌ Error: " + e.getMessage();
        }
    }
    
    @GetMapping("/check-db")
    public String checkDatabase() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total users: ").append(userRepository.count()).append("\n");
        
        for (User user : userRepository.findAll()) {
            sb.append("User: ").append(user.getUsername())
              .append(", Password: ").append(user.getPassword())
              .append("\n");
        }
        
        return sb.toString();
    }
}