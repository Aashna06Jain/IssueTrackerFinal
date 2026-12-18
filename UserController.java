package com.its.userservice.controller;

import com.its.userservice.dto.*;
import com.its.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for User Service (section 7.1 of the case study).
 * Only receives requests and returns responses - all logic is in UserService.
 */
@RestController
@RequestMapping("/api/users")
@Tag(name = "User Service", description = "Sign up, login and user details")
public class UserController {

    @Autowired
    private UserService userService;

    // GET /api/users -> list of all users (200 OK)
    @Operation(summary = "Retrieve a list of all users")
    @GetMapping
    public ResponseEntity<List<LoginResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // POST /api/users -> sign up (201 CREATED)
    // @Valid triggers the validation annotations in SignupRequest
    @Operation(summary = "Create a new user (Sign Up)")
    @PostMapping
    public ResponseEntity<SignupResponse> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.signup(request));
    }

    // POST /api/users/login -> authenticate (200 OK, or 401 via exception handler)
    @Operation(summary = "Authenticate a user and log them in")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

    // GET /api/users/{userId} -> single user (200 OK, or 404 via exception handler)
    @Operation(summary = "Retrieve details of a specific user by user ID")
    @GetMapping("/{userId}")
    public ResponseEntity<LoginResponse> getUserById(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }
}