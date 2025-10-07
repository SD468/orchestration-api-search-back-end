package com.userapi.controller;

import com.userapi.model.User;
import com.userapi.service.DataLoaderService;
import com.userapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Management", description = "APIs for managing users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;
    @Autowired
    private DataLoaderService dataLoaderService;
    
    @Operation(summary = "Load users", description = "Load users from external API")
    @ApiResponse(responseCode = "200", description = "Users loaded successfully")
    @PostMapping("/load")
    public ResponseEntity<String> loadUsers() {
        dataLoaderService.loadUsersFromExternalApi();
        return ResponseEntity.ok("Users loaded successfully");
    }
    
    @Operation(summary = "Search users", description = "Search users by firstName, lastName, or SSN")
    @ApiResponse(responseCode = "200", description = "Users found successfully")
    @GetMapping("/search")
    public ResponseEntity<Page<User>> searchUsers(
            @Parameter(description = "Search term for firstName, lastName, or SSN")
            @RequestParam String query,
            @Parameter(description = "Page number (0-based)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size")
            @RequestParam(defaultValue = "10") int size) {
        
        log.info("Searching users with query: {}, page: {}, size: {}", query, page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<User> users = userService.searchUsersWithHibernateSearchUser(query, pageable);
        return ResponseEntity.ok(users);
    }
    
    @Operation(summary = "Get user by ID", description = "Retrieve a specific user by their ID")
    @ApiResponse(responseCode = "200", description = "User found successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @Parameter(description = "User ID")
            @PathVariable Long id) {
        
        log.info("Getting user by ID: {}", id);
        User user = userService.getUserByIdEntity(id);
        return ResponseEntity.ok(user);
    }
    
    @Operation(summary = "Get user by email", description = "Retrieve a specific user by their email")
    @ApiResponse(responseCode = "200", description = "User found successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(
            @Parameter(description = "User email")
            @PathVariable String email) {
        
        log.info("Getting user by email: {}", email);
        Optional<User> user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user.get());
    }
    
    @Operation(summary = "Get all users", description = "Retrieve all users with pagination and sorting")
    @ApiResponse(responseCode = "200", description = "Users retrieved successfully")
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(@RequestParam(required = false) String search) {
        if (search != null && !search.isBlank()) {
            return ResponseEntity.ok(userService.searchUsers(search));
        }
        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @Operation(summary = "Get users by role", description = "Filter users by their role")
    @ApiResponse(responseCode = "200", description = "Users filtered successfully")
    @GetMapping("/role/{role}")
    public ResponseEntity<Page<User>> getUsersByRole(
            @Parameter(description = "User role")
            @PathVariable String role,
            @Parameter(description = "Page number (0-based)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size")
            @RequestParam(defaultValue = "10") int size) {
        
        log.info("Getting users by role: {}, page: {}, size: {}", role, page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<User> users = userService.getUsersByRoleUser(role, pageable);
        return ResponseEntity.ok(users);
    }
    
    @Operation(summary = "Get available roles", description = "Get list of all available user roles")
    @ApiResponse(responseCode = "200", description = "Roles retrieved successfully")
    @GetMapping("/roles")
    public ResponseEntity<List<String>> getAvailableRoles() {
        log.info("Getting available roles");
        List<String> roles = userService.getAvailableRoles();
        return ResponseEntity.ok(roles);
    }
}
