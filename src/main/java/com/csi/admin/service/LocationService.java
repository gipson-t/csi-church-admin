package com.csi.admin.service;

import com.csi.admin.dto.LocationRequest;
import com.csi.admin.model.Location;
import com.csi.admin.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Location createLocation(LocationRequest request, String createdBy) {
        Location location = new Location();
        location.setName(request.getName());
        location.setType(request.getType());
        location.setAddress(request.getAddress());
        location.setLatitude(request.getLatitude());
        location.setLongitude(request.getLongitude());
        location.setMemberRollNumber(request.getMemberRollNumber());
        location.setPhone(request.getPhone());
        location.setMemberCount(request.getMemberCount() != null ? request.getMemberCount() : 0);
        location.setActive(true);
        location.setCreatedBy(createdBy);

        return locationRepository.save(location);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public List<Location> getLocationsByType(Location.LocationType type) {
        return locationRepository.findByType(type);
    }

    public List<Location> getActiveLocations() {
        return locationRepository.findByActive(true);
    }

    public Location getLocationById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found"));
    }

    public Location updateLocation(Long id, LocationRequest request) {
        Location location = getLocationById(id);
        location.setName(request.getName());
        location.setType(request.getType());
        location.setAddress(request.getAddress());
        location.setLatitude(request.getLatitude());
        location.setLongitude(request.getLongitude());
        location.setMemberRollNumber(request.getMemberRollNumber());
        location.setPhone(request.getPhone());
        location.setMemberCount(request.getMemberCount());
        location.setActive(request.getActive());

        return locationRepository.save(location);
    }

    public void deleteLocation(Long id) {
        Location location = getLocationById(id);
        locationRepository.delete(location);
    }

    public long getTotalActiveLocationCount() {
        return locationRepository.countByActive(true);
    }

    public long countByType(Location.LocationType type) {
        return locationRepository.countByType(type);
    }

    public long getTotalMemberCountFromLocations() {
        return locationRepository.findAll().stream()
                .mapToLong(l -> l.getMemberCount())
                .sum();
    }
}
