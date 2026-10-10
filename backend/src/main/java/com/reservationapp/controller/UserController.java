package com.reservationapp.controller;

import com.reservationapp.dto.UpdateProfileRequest;
import com.reservationapp.dto.UserProfileDto;
import com.reservationapp.security.CurrentUserService;
import com.reservationapp.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users")
public class UserController {

    private final CurrentUserService currentUserService;
    private final UserService userService;

    public UserController(CurrentUserService currentUserService, UserService userService) {
        this.currentUserService = currentUserService;
        this.userService = userService;
    }

    @Operation(summary = "Current user profile")
    @GetMapping("/me")
    public ResponseEntity<UserProfileDto> me() {
        return ResponseEntity.ok(userService.profile(currentUserService.requireUser()));
    }

    @Operation(summary = "Update name and phone")
    @PutMapping("/me")
    public ResponseEntity<UserProfileDto> update(@RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(userService.updateMe(currentUserService.requireUser(), request));
    }
}
