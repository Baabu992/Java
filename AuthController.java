package com.iplus.studentManagement.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthController {
	
	    // ✅ Register endpoint (dummy response)
	    @PostMapping("/register")
	    public String register(@RequestParam String username, @RequestParam String password) {
	        // In real project, save to database
	        return "User '" + username + "' registered successfully!";
	    }

	    // ✅ Login endpoint (dummy check)
	    @PostMapping("/login")
	    public String login(@RequestParam String username, @RequestParam String password) {
	        // Hardcoded check (replace with DB/service in real project)
	        if ("admin".equals(username) && "admin123".equals(password)) {
	            return "Login successful! Welcome, Admin.";
	        } else if ("student".equals(username) && "student123".equals(password)) {
	            return "Login successful! Welcome, Student.";
	        } else {
	            return "Invalid username or password!";
	        }
	    }
	}



	    


