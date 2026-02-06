package com.csi.admin.controller;

import com.csi.admin.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    private static final Logger logger = LoggerFactory.getLogger(ContactController.class);

    @PostMapping("/send")
    public ResponseEntity<ApiResponse<String>> receiveMessage(@RequestBody Map<String, String> contactData) {
        String name = contactData.get("name");
        String email = contactData.get("email");
        String message = contactData.get("message");

        // Log the incoming message - proving the system received it
        logger.info("RECEIVED CONTACT MESSAGE: Name: {}, Email: {}, Message: {}", name, email, message);

        // TODO: In a production environment, you would use JavaMailSender here
        // to send a real email to csichristchurch641062@gmail.com

        return ResponseEntity.ok(ApiResponse.success("Message received by the system! Thank you."));
    }
}
