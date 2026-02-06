package com.csi.admin.service;

import com.csi.admin.dto.AuthResponse;
import com.csi.admin.dto.CreateUserRequest;
import com.csi.admin.dto.LoginRequest;
import com.csi.admin.model.User;
import com.csi.admin.repository.UserRepository;
import com.csi.admin.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Value("${bootstrap.secret.key}")
    private String bootstrapSecret;

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        String token = tokenProvider.generateToken(authentication);
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .user(mapToUserDTO(user))
                .message("Login successful")
                .build();
    }

    public AuthResponse bootstrapSuperAdmin(CreateUserRequest request) {
        if (userRepository.existsByRole(User.UserRole.SUPER_ADMIN)) {
            throw new RuntimeException("Super Admin already exists");
        }

        if (!bootstrapSecret.equals(request.getBootstrapSecret())) {
            throw new RuntimeException("Invalid bootstrap secret");
        }

        User superAdmin = new User();
        superAdmin.setEmail(request.getEmail());
        superAdmin.setPassword(passwordEncoder.encode(request.getPassword()));
        superAdmin.setName(request.getName());
        superAdmin.setPhone(request.getPhone());
        superAdmin.setAddress(request.getAddress());
        superAdmin.setRole(User.UserRole.SUPER_ADMIN);
        superAdmin.setEnabled(true);
        superAdmin.setCreatedBy("BOOTSTRAP");

        userRepository.save(superAdmin);

        String token = tokenProvider.generateTokenFromUsername(superAdmin.getEmail());

        return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .user(mapToUserDTO(superAdmin))
                .message("Super Admin created successfully")
                .build();
    }

    public boolean isBootstrapMode() {
        return !userRepository.existsByRole(User.UserRole.SUPER_ADMIN);
    }

    private AuthResponse.UserDTO mapToUserDTO(User user) {
        return AuthResponse.UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .phone(user.getPhone())
                .address(user.getAddress())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .profilePhotoUrl(user.getProfilePhotoUrl())
                .build();
    }
}
