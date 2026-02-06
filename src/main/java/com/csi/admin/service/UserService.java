package com.csi.admin.service;

import com.csi.admin.dto.CreateUserRequest;
import com.csi.admin.model.User;
import com.csi.admin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(CreateUserRequest request, String createdBy) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (request.getRole() == User.UserRole.SUPER_ADMIN) {
            throw new RuntimeException("Cannot create another Super Admin");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRole(request.getRole());
        user.setEnabled(true);
        user.setCreatedBy(createdBy);

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateUser(String email, CreateUserRequest request) {
        User user = getUserByEmail(email);
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        return userRepository.save(user);
    }

    public void deleteUser(String email) {
        User user = getUserByEmail(email);
        if (user.getRole() == User.UserRole.SUPER_ADMIN) {
            throw new RuntimeException("Cannot delete Super Admin");
        }
        userRepository.delete(user);
    }

    public User toggleUserStatus(String email) {
        User user = getUserByEmail(email);
        if (user.getRole() == User.UserRole.SUPER_ADMIN) {
            throw new RuntimeException("Cannot disable Super Admin");
        }
        user.setEnabled(!user.getEnabled());
        return userRepository.save(user);
    }

    public long getTotalMemberCount() {
        return userRepository.countByRole(User.UserRole.MEMBER);
    }
}
