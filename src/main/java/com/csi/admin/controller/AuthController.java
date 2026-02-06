package com.csi.admin.controller;

import com.csi.admin.dto.ApiResponse;
import com.csi.admin.dto.AuthResponse;
import com.csi.admin.dto.CreateUserRequest;
import com.csi.admin.dto.LoginRequest;
import com.csi.admin.service.AuthService;
import com.csi.admin.service.CustomUserDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Invalid credentials: " + e.getMessage()));
        }
    }

    @PostMapping("/bootstrap-superadmin")
    public ResponseEntity<ApiResponse<AuthResponse>> bootstrapSuperAdmin(
            @Valid @RequestBody CreateUserRequest request) {
        try {
            AuthResponse response = authService.bootstrapSuperAdmin(request);
            return ResponseEntity.ok(ApiResponse.success(response, "Super Admin created"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/bootstrap-status")
    public ResponseEntity<ApiResponse<Boolean>> getBootstrapStatus() {
        boolean isBootstrap = authService.isBootstrapMode();
        return ResponseEntity.ok(ApiResponse.success(isBootstrap,
                isBootstrap ? "Bootstrap mode active" : "System initialized"));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<AuthResponse.UserDTO>> getCurrentUser(Authentication authentication) {
        try {
            var user = userDetailsService.loadUserEntityByEmail(authentication.getName());
            AuthResponse.UserDTO userDTO = AuthResponse.UserDTO.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .name(user.getName())
                    .phone(user.getPhone())
                    .address(user.getAddress())
                    .role(user.getRole())
                    .enabled(user.getEnabled())
                    .profilePhotoUrl(user.getProfilePhotoUrl())
                    .build();
            return ResponseEntity.ok(ApiResponse.success(userDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
