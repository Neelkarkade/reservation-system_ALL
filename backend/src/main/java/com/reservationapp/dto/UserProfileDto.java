package com.reservationapp.dto;

import com.reservationapp.entity.User;
import com.reservationapp.entity.UserRole;

public class UserProfileDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private UserRole role;

    public static UserProfileDto from(User user) {
        UserProfileDto d = new UserProfileDto();
        d.id = user.getId();
        d.name = user.getName();
        d.email = user.getEmail();
        d.phone = user.getPhone();
        d.role = user.getRole();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}
