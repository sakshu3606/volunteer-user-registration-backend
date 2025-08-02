package com.backend.RegisteringUser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RegisteringUserApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegisteringUserApplication.class, args);
		
		 System.out.println("\n=================================");
	     System.out.println("🚀 User Registration Backend Started Successfully!");
	     System.out.println("=================================");
	     System.out.println("📍 Server running on: http://localhost:8080");
	     System.out.println("🔗 H2 Console: http://localhost:8080/h2-console");
	     System.out.println("📊 API Base URL: http://localhost:8080/api");
	     System.out.println("=================================");
	     System.out.println("👤 Default Admin Credentials:");
	     System.out.println("   Email: admin@example.com");
	     System.out.println("   Password: admin123");
	     System.out.println("=================================");
	     System.out.println("🧪 Test Users Available:");
	     System.out.println("   Volunteer: volunteer@example.com / volunteer123");
	     System.out.println("   Intern: intern@example.com / intern123");
	     System.out.println("=================================\n");
	}

}
