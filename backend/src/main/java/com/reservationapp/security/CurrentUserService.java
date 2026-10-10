package com.reservationapp.security;

import com.reservationapp.entity.User;
import com.reservationapp.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {

    private final UserService userService;

    public CurrentUserService(UserService userService) {
        this.userService = userService;
    }

    public User requireUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) {
            throw new com.reservationapp.exception.ApiException(401, "Unauthorized");
        }
        return userService.getByEmail(auth.getName());
    }
}
