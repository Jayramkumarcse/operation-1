package com.learningera.controller;

import com.learningera.dto.JwtResponse;
import com.learningera.dto.LoginRequest;
import com.learningera.dto.SignupRequest;
import com.learningera.entity.User;
import com.learningera.security.JwtTokenProvider;
import com.learningera.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtTokenProvider.generateToken(authentication);

            User user = (User) authentication.getPrincipal();
            return ResponseEntity.ok(new JwtResponse(jwt, 
                                                    user.getId(),
                                                    user.getEmail(), 
                                                    user.getFirstName(),
                                                    user.getLastName(),
                                                    user.getRole().name()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: Invalid credentials!");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        try {
            if (userService.existsByEmail(signUpRequest.getEmail())) {
                return ResponseEntity.badRequest().body("Error: Email is already taken!");
            }

            // Create new user account
            User user = new User(signUpRequest.getFirstName(),
                               signUpRequest.getLastName(), 
                               signUpRequest.getEmail(),
                               signUpRequest.getPassword());

            // Set role
            if (signUpRequest.getRole().equalsIgnoreCase("instructor")) {
                user.setRole(User.Role.INSTRUCTOR);
            } else {
                user.setRole(User.Role.STUDENT);
            }

            userService.createUser(user);

            return ResponseEntity.ok().body("User registered successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/check-email")
    public ResponseEntity<?> checkEmailAvailability(@RequestParam String email) {
        boolean isAvailable = !userService.existsByEmail(email);
        return ResponseEntity.ok().body(isAvailable);
    }
}