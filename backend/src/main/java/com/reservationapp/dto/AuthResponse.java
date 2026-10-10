package com.reservationapp.dto;

import com.reservationapp.entity.User;
import com.reservationapp.entity.UserRole;

public class AuthResponse {
    private String token;
    private Long userId;
    private String name;
    private String email;
    private UserRole role;

    public static AuthResponse from(String token, User user) {
        AuthResponse r = new AuthResponse();
        r.token = token;
        r.userId = user.getId();
        r.name = user.getName();
        r.email = user.getEmail();
        r.role = user.getRole();
        return r;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}
