package com.csi.admin.service;

import com.csi.admin.model.EmergencyStatus;
import com.csi.admin.repository.EmergencyStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyService {

    @Autowired
    private EmergencyStatusRepository emergencyStatusRepository;

    public EmergencyStatus toggleEmergency(String updatedBy, String message) {
        EmergencyStatus current = getCurrentStatus();

        EmergencyStatus newStatus = new EmergencyStatus();
        newStatus.setStatus(current.getStatus() == EmergencyStatus.Status.ON ? EmergencyStatus.Status.OFF
                : EmergencyStatus.Status.ON);
        newStatus.setUpdatedBy(updatedBy);
        newStatus.setMessage(message);

        return emergencyStatusRepository.save(newStatus);
    }

    public EmergencyStatus getCurrentStatus() {
        return emergencyStatusRepository.findLatestStatus()
                .orElseGet(() -> {
                    EmergencyStatus initial = new EmergencyStatus();
                    initial.setStatus(EmergencyStatus.Status.OFF);
                    initial.setUpdatedBy("SYSTEM");
                    initial.setMessage("Initial status");
                    return emergencyStatusRepository.save(initial);
                });
    }

    public List<EmergencyStatus> getStatusHistory() {
        return emergencyStatusRepository.findAll();
    }

    public EmergencyStatus broadcastAlert(String updatedBy, String message) {
        EmergencyStatus current = getCurrentStatus();
        if (current.getStatus() == EmergencyStatus.Status.OFF) {
            throw new RuntimeException("Cannot broadcast when emergency mode is OFF");
        }

        // TODO: Integrate Firebase Cloud Messaging here
        // Send push notification to all users

        EmergencyStatus broadcast = new EmergencyStatus();
        broadcast.setStatus(EmergencyStatus.Status.ON);
        broadcast.setUpdatedBy(updatedBy);
        broadcast.setMessage("BROADCAST: " + message);

        return emergencyStatusRepository.save(broadcast);
    }
}
