package com.csi.admin.controller;

import com.csi.admin.dto.ApiResponse;
import com.csi.admin.model.EmergencyStatus;
import com.csi.admin.service.EmergencyService;
import com.csi.admin.service.LocationService;
import com.csi.admin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locationService;

    @Autowired
    private EmergencyService emergencyService;

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalMembers = locationService.getTotalMemberCountFromLocations();
        long totalChurches = locationService.countByType(com.csi.admin.model.Location.LocationType.CHURCH);
        long totalPrayerHouses = locationService.countByType(com.csi.admin.model.Location.LocationType.PRAYER_HOUSE);
        long totalMemberHomes = locationService.countByType(com.csi.admin.model.Location.LocationType.MEMBER_HOME);

        EmergencyStatus currentEmergency = emergencyService.getCurrentStatus();

        stats.put("totalMembers", totalMembers);
        stats.put("activeMembers", totalMembers); // For now same as total
        stats.put("totalChurches", totalChurches);
        stats.put("totalPrayerHouses", totalPrayerHouses);
        stats.put("totalMemberHomes", totalMemberHomes);
        stats.put("activeLocations", locationService.getTotalActiveLocationCount());
        stats.put("emergencyStatus", currentEmergency.getStatus().name());
        stats.put("latestEmergencyMessage", currentEmergency.getMessage());

        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}
