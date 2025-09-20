package com.game_puni.game_app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// --- DTO for Login Request ---
// You need to create this simple class in a 'dto' package (e.g., AuthRequest.java)
class LoginRequest {
    private String username;
    private String password;
    // Getters and Setters (or use @Data from Lombok)
    // ...
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;

    // Inject AuthenticationManager (provided by Spring Security)
    public AuthController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    /**
     * Handles the /api/auth/login endpoint (from the Login Page design).
     */
    @PostMapping("/login")
    public ResponseEntity<String> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Use the AuthenticationManager to authenticate the user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // Set the authenticated object in the SecurityContext
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // In a real application, you would return a JWT or a success message
        return ResponseEntity.ok("User logged in successfully! Welcome: " + loginRequest.getUsername());
    }
}