package com.csi.admin.controller;

import com.csi.admin.dto.ApiResponse;
import com.csi.admin.model.EmergencyStatus;
import com.csi.admin.service.EmergencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/emergency")
@CrossOrigin(origins = "*")
public class EmergencyController {

    @Autowired
    private EmergencyService emergencyService;

    @PostMapping("/toggle")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<EmergencyStatus>> toggleEmergency(
            @RequestBody(required = false) Map<String, String> body,
            Authentication authentication) {
        try {
            String message = body != null ? body.get("message") : "Emergency status toggled";
            EmergencyStatus status = emergencyService.toggleEmergency(authentication.getName(), message);
            return ResponseEntity.ok(ApiResponse.success(status, "Emergency status updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/status")
    public ResponseEntity<ApiResponse<EmergencyStatus>> getCurrentStatus() {
        EmergencyStatus status = emergencyService.getCurrentStatus();
        return ResponseEntity.ok(ApiResponse.success(status));
    }

    @GetMapping("/history")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<List<EmergencyStatus>>> getStatusHistory() {
        List<EmergencyStatus> history = emergencyService.getStatusHistory();
        return ResponseEntity.ok(ApiResponse.success(history));
    }

    @PostMapping("/broadcast")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<EmergencyStatus>> broadcastAlert(@RequestBody Map<String, String> body,
            Authentication authentication) {
        try {
            String message = body.getOrDefault("message", "Emergency alert");
            EmergencyStatus status = emergencyService.broadcastAlert(authentication.getName(), message);
            return ResponseEntity.ok(ApiResponse.success(status, "Alert broadcasted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
