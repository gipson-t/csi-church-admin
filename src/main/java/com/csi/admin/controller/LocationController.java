package com.csi.admin.controller;

import com.csi.admin.dto.ApiResponse;
import com.csi.admin.dto.LocationRequest;
import com.csi.admin.model.Location;
import com.csi.admin.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<ApiResponse<Location>> createLocation(@Valid @RequestBody LocationRequest request,
            Authentication authentication) {
        try {
            Location location = locationService.createLocation(request, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(location, "Location created successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Location>>> getAllLocations() {
        List<Location> locations = locationService.getAllLocations();
        return ResponseEntity.ok(ApiResponse.success(locations));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Location>>> getActiveLocations() {
        List<Location> locations = locationService.getActiveLocations();
        return ResponseEntity.ok(ApiResponse.success(locations));
    }

    @GetMapping("/by-type/{type}")
    public ResponseEntity<ApiResponse<List<Location>>> getLocationsByType(@PathVariable Location.LocationType type) {
        List<Location> locations = locationService.getLocationsByType(type);
        return ResponseEntity.ok(ApiResponse.success(locations));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Location>> getLocationById(@PathVariable Long id) {
        try {
            Location location = locationService.getLocationById(id);
            return ResponseEntity.ok(ApiResponse.success(location));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<ApiResponse<Location>> updateLocation(@PathVariable Long id,
            @Valid @RequestBody LocationRequest request) {
        try {
            Location location = locationService.updateLocation(id, request);
            return ResponseEntity.ok(ApiResponse.success(location, "Location updated successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteLocation(@PathVariable Long id) {
        try {
            locationService.deleteLocation(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Location deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
