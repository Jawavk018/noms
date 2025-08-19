package com.noms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    
    // Constructor with just token (for backward compatibility)
    public AuthenticationResponse(String token) {
        this.token = token;
        this.type = "Bearer";
    }
    
    // Constructor with token and username
    public AuthenticationResponse(String token, String username) {
        this.token = token;
        this.type = "Bearer";
        this.username = username;
    }
}