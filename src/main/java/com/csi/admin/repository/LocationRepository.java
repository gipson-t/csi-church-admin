package com.csi.admin.repository;

import com.csi.admin.model.Location;
import com.csi.admin.model.Location.LocationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Location entity
 */
@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    /**
     * Find locations by type
     */
    List<Location> findByType(LocationType type);

    /**
     * Find active locations
     */
    List<Location> findByActive(Boolean active);

    /**
     * Find locations by type and active status
     */
    List<Location> findByTypeAndActive(LocationType type, Boolean active);

    /**
     * Count locations by type
     */
    long countByType(LocationType type);

    /**
     * Count active locations
     */
    long countByActive(Boolean active);

    /**
     * Find locations within bounding box (for map queries)
     */
    List<Location> findByLatitudeBetweenAndLongitudeBetween(
            Double minLat, Double maxLat, Double minLng, Double maxLng);
}
