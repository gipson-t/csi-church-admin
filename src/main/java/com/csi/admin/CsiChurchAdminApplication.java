package com.csi.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CSI Church Administration System - Main Application
 * 
 * Features:
 * - JWT Authentication with API Key validation
 * - Role-based access control (SUPER_ADMIN > ADMIN > MEMBER)
 * - Bootstrap mode for first Super Admin creation
 * - Emergency alert system
 * - Location management with Google Maps integration
 * - MySQL database with JPA/Hibernate
 * - RESTful API architecture
 * 
 * @author CSI Development Team
 * @version 1.0.0
 */
@SpringBootApplication
public class CsiChurchAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(CsiChurchAdminApplication.class, args);

        System.out.println("\n" +
                "╔═══════════════════════════════════════════════════════════════╗\n" +
                "║                                                               ║\n" +
                "║   CSI CHURCH ADMINISTRATION SYSTEM                           ║\n" +
                "║   Church of South India - Digital Management Platform        ║\n" +
                "║                                                               ║\n" +
                "║   Status: ✓ RUNNING                                          ║\n" +
                "║   Port: 8080                                                  ║\n" +
                "║   API Docs: http://localhost:8080/api                        ║\n" +
                "║                                                               ║\n" +
                "║   Security: JWT + API Key                                    ║\n" +
                "║   Database: MySQL (JPA/Hibernate)                            ║\n" +
                "║   Version: 1.0.0                                             ║\n" +
                "║                                                               ║\n" +
                "╚═══════════════════════════════════════════════════════════════╝\n");
    }
}
