	package com.learning.learning_platform.controller;
	
	import com.learning.learning_platform.dto.UserRequest;
	import com.learning.learning_platform.dto.UserResponse;
	import com.learning.learning_platform.service.UserService;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;
	
	@RestController
	@RequestMapping("/api/users")
	public class UserController {
	
	    private final UserService userService;
	
	    public UserController(UserService userService) {
	        this.userService = userService;
	    }
	
	    // ✅ Health check
	    @GetMapping("/ping")
	    public String ping() {
	        return "User Service is running 🚀";
	    }
	
	    // Register new user
	    @PostMapping("/register")
	    public ResponseEntity<UserResponse> registerUser(@RequestBody UserRequest request) {
	        return ResponseEntity.ok(userService.registerUser(request));
	    }
	
	    // Get user by email
	    @GetMapping("/{email}")
	    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
	        return ResponseEntity.ok(userService.getUserByEmail(email));
	    }
	}
