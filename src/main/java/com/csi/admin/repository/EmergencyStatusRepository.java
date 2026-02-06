package com.csi.admin.repository;

import com.csi.admin.model.EmergencyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for EmergencyStatus entity
 */
@Repository
public interface EmergencyStatusRepository extends JpaRepository<EmergencyStatus, Long> {

    /**
     * Get the latest emergency status
     */
    @Query("SELECT e FROM EmergencyStatus e ORDER BY e.timestamp DESC LIMIT 1")
    Optional<EmergencyStatus> findLatestStatus();

    /**
     * Find all status updates by updater
     */
    java.util.List<EmergencyStatus> findByUpdatedByOrderByTimestampDesc(String updatedBy);
}
