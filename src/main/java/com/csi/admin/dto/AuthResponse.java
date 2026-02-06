package com.csi.admin.dto;

import com.csi.admin.model.User;

/**
 * Response DTO for authentication success
 */
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private UserDTO user;
    private String message;

    public AuthResponse() {
    }

    public AuthResponse(String token, String type, UserDTO user, String message) {
        this.token = token;
        this.type = type;
        this.user = user;
        this.message = message;
    }

    // Static Builder Helper
    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Nested User DTO for safe data exposure
     */
    public static class UserDTO {
        private Long id;
        private String email;
        private String name;
        private String phone;
        private String address;
        private User.UserRole role;
        private Boolean enabled;
        private String profilePhotoUrl;

        public UserDTO() {
        }

        public UserDTO(Long id, String email, String name, String phone, String address, User.UserRole role,
                Boolean enabled, String profilePhotoUrl) {
            this.id = id;
            this.email = email;
            this.name = name;
            this.phone = phone;
            this.address = address;
            this.role = role;
            this.enabled = enabled;
            this.profilePhotoUrl = profilePhotoUrl;
        }

        public static UserDTOBuilder builder() {
            return new UserDTOBuilder();
        }

        // Getters and Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public User.UserRole getRole() {
            return role;
        }

        public void setRole(User.UserRole role) {
            this.role = role;
        }

        public Boolean getEnabled() {
            return enabled;
        }

        public void setEnabled(Boolean enabled) {
            this.enabled = enabled;
        }

        public String getProfilePhotoUrl() {
            return profilePhotoUrl;
        }

        public void setProfilePhotoUrl(String profilePhotoUrl) {
            this.profilePhotoUrl = profilePhotoUrl;
        }
    }

    // Manual Builder Classes to satisfy existing code
    public static class AuthResponseBuilder {
        private String token;
        private String type = "Bearer";
        private UserDTO user;
        private String message;

        public AuthResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public AuthResponseBuilder type(String type) {
            this.type = type;
            return this;
        }

        public AuthResponseBuilder user(UserDTO user) {
            this.user = user;
            return this;
        }

        public AuthResponseBuilder message(String message) {
            this.message = message;
            return this;
        }

        public AuthResponse build() {
            return new AuthResponse(token, type, user, message);
        }
    }

    public static class UserDTOBuilder {
        private Long id;
        private String email;
        private String name;
        private String phone;
        private String address;
        private User.UserRole role;
        private Boolean enabled;
        private String profilePhotoUrl;

        public UserDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public UserDTOBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public UserDTOBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public UserDTOBuilder address(String address) {
            this.address = address;
            return this;
        }

        public UserDTOBuilder role(User.UserRole role) {
            this.role = role;
            return this;
        }

        public UserDTOBuilder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public UserDTOBuilder profilePhotoUrl(String profilePhotoUrl) {
            this.profilePhotoUrl = profilePhotoUrl;
            return this;
        }

        public UserDTO build() {
            return new UserDTO(id, email, name, phone, address, role, enabled, profilePhotoUrl);
        }
    }
}
