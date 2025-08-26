package com.landpermit.landpermit.dto;

import com.landpermit.landpermit.enums.PermitStatus;
import com.landpermit.landpermit.enums.PermitType;
import java.time.Instant;
import java.time.LocalDate;

public class AdminPermitDTO {
    private Long id;

    private String applicantName;

    private String nationalIdOrCr;

    private PermitType permitType;

    private String purpose;
    private Double area;

    private String locationDetails;

    private LocalDate startDate;

    private LocalDate endDate;

    private String contactNumber;

    private String email;
    private PermitStatus status;

    private String adminComment;

    private String createdBy;

    private Instant createdAt;

    private Instant updatedAt;

    // Default constructor
    public AdminPermitDTO() {
    }

    // Constructor from Permit entity
    public AdminPermitDTO(Long id, String applicantName, String nationalIdOrCr,
            PermitType permitType, String purpose, Double area,
            String locationDetails, LocalDate startDate, LocalDate endDate,
            String contactNumber, String email, PermitStatus status,
            String adminComment, String createdBy, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.applicantName = applicantName;
        this.nationalIdOrCr = nationalIdOrCr;
        this.permitType = permitType;
        this.purpose = purpose;
        this.area = area;
        this.locationDetails = locationDetails;
        this.startDate = startDate;
        this.endDate = endDate;
        this.contactNumber = contactNumber;
        this.email = email;
        this.status = status;
        this.adminComment = adminComment;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getNationalIdOrCr() {
        return nationalIdOrCr;
    }

    public void setNationalIdOrCr(String nationalIdOrCr) {
        this.nationalIdOrCr = nationalIdOrCr;
    }

    public PermitType getPermitType() {
        return permitType;
    }

    public void setPermitType(PermitType permitType) {
        this.permitType = permitType;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public String getLocationDetails() {
        return locationDetails;
    }

    public void setLocationDetails(String locationDetails) {
        this.locationDetails = locationDetails;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public PermitStatus getStatus() {
        return status;
    }

    public void setStatus(PermitStatus status) {
        this.status = status;
    }

    public String getAdminComment() {
        return adminComment;
    }

    public void setAdminComment(String adminComment) {
        this.adminComment = adminComment;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
