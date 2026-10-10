package com.reservationapp.service;

import com.reservationapp.dto.RegisterRequest;
import com.reservationapp.dto.UpdateProfileRequest;
import com.reservationapp.dto.UserProfileDto;
import com.reservationapp.entity.User;
import com.reservationapp.entity.UserRole;
import com.reservationapp.exception.ApiException;
import com.reservationapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new ApiException(409, "Email already registered");
        }
        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword().trim()));
        user.setPhone(request.getPhone());
        user.setRole(UserRole.USER);
        User saved = userRepository.save(user);
        log.info("Registered user {}", saved.getEmail());
        return saved;
    }

    public User authenticate(String email, String rawPassword) {
        if (email == null || rawPassword == null) {
            throw new ApiException(403, "Invalid credentials");
        }
        User user = userRepository.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new ApiException(403, "Invalid credentials"));
        if (!passwordEncoder.matches(rawPassword.trim(), user.getPassword())) {
            throw new ApiException(403, "Invalid credentials");
        }
        return user;
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(404, "User not found"));
    }

    public UserProfileDto profile(User user) {
        return UserProfileDto.from(user);
    }

    public UserProfileDto updateMe(User user, UpdateProfileRequest request) {
        if (request.getName() != null && !request.getName().isBlank()) {
            user.setName(request.getName().trim());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone().trim());
        }
        return UserProfileDto.from(userRepository.save(user));
    }
}
