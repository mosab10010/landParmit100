package com.landpermit.landpermit.entities;

import com.landpermit.landpermit.enums.PermitStatus;
import com.landpermit.landpermit.enums.PermitType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Permit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String applicantName;

    @NotBlank
    private String nationalIdOrCr;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PermitType permitType;

    @NotBlank
    @Column(length = 4000)
    private String purpose;

    @NotNull
    @Positive
    private Double area;

    @NotBlank
    @Column(length = 1000)
    private String locationDetails;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;

    @NotBlank
    private String contactNumber;

    @Email
    @NotBlank
    private String email;

    @Enumerated(EnumType.STRING)
    private PermitStatus status = PermitStatus.PENDING;

    @Column(length = 2000)
    private String adminComment;

    // اسم المستخدم من Basic Auth
    private String createdBy;

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    @OneToMany(mappedBy = "permit", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Attachment> attachments = new ArrayList<>();

    // ===== Lifecycle hooks =====
    @PrePersist
    protected void onCreate() {
        if (createdAt == null)
            createdAt = Instant.now();
        if (updatedAt == null)
            updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    // ===== Getters / Setters =====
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

    public List<Attachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments.clear();
        if (attachments != null) {
            for (Attachment a : attachments)
                addAttachment(a);
        }
    }

    // ===== Helpers to keep the relationship in sync =====
    public void addAttachment(Attachment attachment) {
        if (attachment == null)
            return;
        attachments.add(attachment);
        attachment.setPermit(this);
    }

    public void removeAttachment(Attachment attachment) {
        if (attachment == null)
            return;
        attachments.remove(attachment);
        attachment.setPermit(null);
    }
}
