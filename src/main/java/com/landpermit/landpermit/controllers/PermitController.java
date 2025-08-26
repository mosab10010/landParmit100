package com.landpermit.landpermit.controllers;

import com.landpermit.landpermit.dto.PermitDTO;
import com.landpermit.landpermit.entities.Attachment;
import com.landpermit.landpermit.entities.Permit;
import com.landpermit.landpermit.enums.PermitStatus;
import com.landpermit.landpermit.repositories.AttachmentRepository;
import com.landpermit.landpermit.repositories.PermitRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Permit Management", description = "APIs for managing land use permits")
public class PermitController {

    private final PermitRepository permitRepo;
    private final AttachmentRepository attRepo;

    public PermitController(PermitRepository permitRepo, AttachmentRepository attRepo) {
        this.permitRepo = permitRepo;
        this.attRepo = attRepo;
    }

    @Operation(summary = "Get all permits", description = "Retrieves all permits")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permits retrieved successfully")
    })
    @GetMapping("/permits")
    public ResponseEntity<List<Permit>> getAll() {
        List<Permit> list = permitRepo.findAll();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Get user's permits", description = "Retrieves all permits (no authentication required)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permits retrieved successfully")
    })
    @GetMapping("/permits/mine")
    public ResponseEntity<List<Permit>> getMyPermits() {
        try {
            // Since no authentication, return all permits
            List<Permit> list = permitRepo.findAll();
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            // Log the error and return empty list for now
            System.err.println("Error in getMyPermits: " + e.getMessage());
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @Operation(summary = "Create a new permit", description = "Creates a new land use permit application")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permit created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping("/permits")
    public ResponseEntity<Permit> create(@Valid @RequestBody PermitDTO dto) {
        Permit p = new Permit();
        p.setApplicantName(dto.applicantName());
        p.setNationalIdOrCr(dto.nationalIdOrCr());
        p.setPermitType(dto.permitType());
        p.setPurpose(dto.purpose());
        p.setArea(dto.area());
        p.setLocationDetails(dto.locationDetails());
        p.setStartDate(dto.startDate());
        p.setEndDate(dto.endDate());
        p.setContactNumber(dto.contactNumber());
        p.setEmail(dto.email());
        p.setStatus(PermitStatus.PENDING);
        p.setCreatedBy("anonymous"); // Default user since no authentication
        p.setCreatedAt(Instant.now());
        p.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(permitRepo.save(p));
    }

    @Operation(summary = "Get permit by ID", description = "Retrieves a specific permit by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permit retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Permit not found")
    })
    @GetMapping("/permits/{id}")
    public ResponseEntity<Permit> getOne(@PathVariable Long id) {
        return permitRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update permit", description = "Updates an existing permit")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permit updated successfully"),
            @ApiResponse(responseCode = "404", description = "Permit not found")
    })
    @PutMapping("/permits/{id}")
    public ResponseEntity<Permit> update(@PathVariable Long id, @Valid @RequestBody PermitDTO dto) {
        Optional<Permit> op = permitRepo.findById(id);
        if (op.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Permit p = op.get();
        p.setApplicantName(dto.applicantName());
        p.setNationalIdOrCr(dto.nationalIdOrCr());
        p.setPermitType(dto.permitType());
        p.setPurpose(dto.purpose());
        p.setArea(dto.area());
        p.setLocationDetails(dto.locationDetails());
        p.setStartDate(dto.startDate());
        p.setEndDate(dto.endDate());
        p.setContactNumber(dto.contactNumber());
        p.setEmail(dto.email());
        p.setStatus(PermitStatus.PENDING);
        p.setAdminComment(null);
        p.setUpdatedAt(Instant.now());

        return ResponseEntity.ok(permitRepo.save(p));
    }

    @Operation(summary = "Delete permit", description = "Deletes a permit by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permit deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Permit not found")
    })
    @DeleteMapping("/permits/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!permitRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        permitRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Upload attachments", description = "Uploads multiple files for a permit")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Files uploaded successfully"),
            @ApiResponse(responseCode = "404", description = "Permit not found")
    })
    @PostMapping(value = "/permits/{id}/attachments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> upload(@PathVariable Long id, @RequestParam("files") List<MultipartFile> files)
            throws Exception {
        Optional<Permit> op = permitRepo.findById(id);
        if (op.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Permit p = op.get();

        for (MultipartFile f : files) {
            if (f.isEmpty())
                continue;
            Attachment a = new Attachment();
            a.setPermit(p);
            a.setFileName(f.getOriginalFilename());
            a.setContentType(f.getContentType());
            a.setData(f.getBytes());
            a.setUploadedAt(Instant.now());
            attRepo.save(a);
        }
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "List attachments", description = "Lists all attachments for a permit")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Attachments retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Permit not found")
    })
    @GetMapping("/permits/{id}/attachments")
    public ResponseEntity<List<Map<String, Object>>> listAttachments(@PathVariable Long id) {
        return permitRepo.findById(id)
                .map(p -> {
                    List<Map<String, Object>> list = p.getAttachments().stream().map(a -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("id", a.getId());
                        map.put("fileName", a.getFileName());
                        map.put("contentType", a.getContentType());
                        map.put("uploadedAt", a.getUploadedAt());
                        return map;
                    }).toList();
                    return ResponseEntity.ok(list);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Download attachment", description = "Downloads a specific attachment file")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "File downloaded successfully"),
            @ApiResponse(responseCode = "404", description = "Attachment not found")
    })
    @GetMapping("/attachments/{attId}/download")
    public ResponseEntity<byte[]> download(@PathVariable("attId") Long attId) {
        Optional<Attachment> oa = attRepo.findById(attId);
        if (oa.isEmpty())
            return ResponseEntity.notFound().build();

        Attachment a = oa.get();

        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.parseMediaType(
                Optional.ofNullable(a.getContentType()).orElse(MediaType.APPLICATION_OCTET_STREAM_VALUE)));
        h.setContentDisposition(ContentDisposition.attachment()
                .filename(a.getFileName() == null ? "file" : a.getFileName()).build());
        return new ResponseEntity<>(a.getData(), h, HttpStatus.OK);
    }
}
