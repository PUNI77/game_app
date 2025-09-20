package com.game_puni.game_app.dto;

import lombok.Data;

@Data // For Getters and Setters
public class LoginRequest {
    private String username;
    private String password;
}