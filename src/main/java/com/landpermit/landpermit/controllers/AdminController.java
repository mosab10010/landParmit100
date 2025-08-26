package com.landpermit.landpermit.controllers;

import com.landpermit.landpermit.entities.Permit;
import com.landpermit.landpermit.enums.PermitStatus;
import com.landpermit.landpermit.repositories.PermitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private PermitRepository permitRepo;

    @GetMapping("/test")
    public Map<String, String> test() {
        return Map.of("message", "Admin controller is working");
    }

    @GetMapping("/permits-list")
    public ResponseEntity<?> getPermitsList() {
        try {
            // Get all permits from database
            List<Permit> permits = permitRepo.findAll();

            // Create simple response
            List<Map<String, Object>> response = new ArrayList<>();

            for (Permit permit : permits) {
                Map<String, Object> permitData = new HashMap<>();
                permitData.put("id", permit.getId());
                permitData.put("applicantName", permit.getApplicantName());
                permitData.put("nationalIdOrCr", permit.getNationalIdOrCr());
                permitData.put("permitType", permit.getPermitType().toString());
                permitData.put("purpose", permit.getPurpose());
                permitData.put("area", permit.getArea());
                permitData.put("locationDetails", permit.getLocationDetails());
                permitData.put("startDate", permit.getStartDate().toString());
                permitData.put("endDate", permit.getEndDate().toString());
                permitData.put("contactNumber", permit.getContactNumber());
                permitData.put("email", permit.getEmail());
                permitData.put("status", permit.getStatus().toString());
                permitData.put("adminComment", permit.getAdminComment() != null ? permit.getAdminComment() : "");
                permitData.put("createdBy", permit.getCreatedBy() != null ? permit.getCreatedBy() : "");
                permitData.put("createdAt", permit.getCreatedAt() != null ? permit.getCreatedAt().toString() : "");
                permitData.put("updatedAt", permit.getUpdatedAt() != null ? permit.getUpdatedAt().toString() : "");
                response.add(permitData);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            System.err.println("Error in permits list endpoint: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Database error: " + e.getMessage()));
        }
    }

    @GetMapping("/permits")
    public ResponseEntity<?> all(
            @RequestParam(required = false) PermitStatus status) {
        try {
            // Get all permits from database - same code as permits-list
            List<Permit> permits = permitRepo.findAll();

            // Filter by status if specified
            if (status != null) {
                permits = permits.stream()
                        .filter(p -> p.getStatus() == status)
                        .toList();
            }

            // Create simple response
            List<Map<String, Object>> response = new ArrayList<>();

            for (Permit permit : permits) {
                Map<String, Object> permitData = new HashMap<>();
                permitData.put("id", permit.getId());
                permitData.put("applicantName", permit.getApplicantName());
                permitData.put("nationalIdOrCr", permit.getNationalIdOrCr());
                permitData.put("permitType", permit.getPermitType().toString());
                permitData.put("purpose", permit.getPurpose());
                permitData.put("area", permit.getArea());
                permitData.put("locationDetails", permit.getLocationDetails());
                permitData.put("startDate", permit.getStartDate().toString());
                permitData.put("endDate", permit.getEndDate().toString());
                permitData.put("contactNumber", permit.getContactNumber());
                permitData.put("email", permit.getEmail());
                permitData.put("status", permit.getStatus().toString());
                permitData.put("adminComment", permit.getAdminComment() != null ? permit.getAdminComment() : "");
                permitData.put("createdBy", permit.getCreatedBy() != null ? permit.getCreatedBy() : "");
                permitData.put("createdAt", permit.getCreatedAt() != null ? permit.getCreatedAt().toString() : "");
                permitData.put("updatedAt", permit.getUpdatedAt() != null ? permit.getUpdatedAt().toString() : "");
                response.add(permitData);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            System.err.println("Error in admin permits endpoint: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Database error: " + e.getMessage()));
        }
    }

    @PutMapping("/permits/{permitId}/approve")
    public ResponseEntity<?> approve(@PathVariable("permitId") Long permitId) {
        try {
            Optional<Permit> permitOpt = permitRepo.findById(permitId);
            if (permitOpt.isPresent()) {
                Permit permit = permitOpt.get();
                permit.setStatus(PermitStatus.APPROVED);
                permit.setAdminComment(null);
                permitRepo.save(permit);
                return ResponseEntity.ok(Map.of("message", "Permit approved successfully", "permitId", permitId));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            System.err.println("Error approving permit: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to approve permit: " + e.getMessage()));
        }
    }

    @PutMapping("/permits/{permitId}/reject")
    public ResponseEntity<?> reject(@PathVariable("permitId") Long permitId, @RequestBody Map<String, String> body) {
        try {
            Optional<Permit> permitOpt = permitRepo.findById(permitId);
            if (permitOpt.isPresent()) {
                Permit permit = permitOpt.get();
                permit.setStatus(PermitStatus.REJECTED);
                permit.setAdminComment(body.getOrDefault("comment", ""));
                permitRepo.save(permit);
                return ResponseEntity.ok(Map.of("message", "Permit rejected successfully", "permitId", permitId));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            System.err.println("Error rejecting permit: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to reject permit: " + e.getMessage()));
        }
    }

    @PutMapping("/permits/{permitId}/request-edit")
    public ResponseEntity<?> requestEdit(@PathVariable("permitId") Long permitId,
            @RequestBody Map<String, String> body) {
        try {
            Optional<Permit> permitOpt = permitRepo.findById(permitId);
            if (permitOpt.isPresent()) {
                Permit permit = permitOpt.get();
                permit.setStatus(PermitStatus.EDIT_REQUESTED);
                permit.setAdminComment(body.getOrDefault("comment", "Please edit"));
                permitRepo.save(permit);
                return ResponseEntity.ok(Map.of("message", "Edit requested successfully", "permitId", permitId));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            System.err.println("Error requesting edit: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to request edit: " + e.getMessage()));
        }
    }
}