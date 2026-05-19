package com.rbac;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rbac.repository.UserRepository;

@SpringBootApplication
public class RbacApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RbacApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("🚀 RBAC SYSTEM STARTED SUCCESSFULLY!");
        System.out.println("========================================");
        System.out.println("📝 H2 Console: http://localhost:8080/h2-console");
        System.out.println("   JDBC URL: jdbc:h2:mem:rbacdb");
        System.out.println("   Username: sa");
        System.out.println("   Password: password");
        System.out.println("\n🔐 Default Users:");
        System.out.println("   Admin - Username: admin, Password: password123");
        System.out.println("   Manager - Username: john.doe, Password: password123");
        System.out.println("   User - Username: jane.smith, Password: password123");
        System.out.println("\n📚 API Documentation:");
        System.out.println("   Base URL: http://localhost:8080/api");
        System.out.println("   Login POST: /api/auth/login");
        System.out.println("   Users GET: /api/users");
        System.out.println("========================================\n");
    }
    
    @Bean
    public CommandLineRunner demoData(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        return args -> {
            // This ensures data.sql is loaded
            System.out.println("Initializing database with sample data...");
        };
    }
}