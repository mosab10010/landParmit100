/*package com.landpermit.landpermit.domain;

import com.landpermit.landpermit.util.PermitStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "permits")
public class Permit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private User applicant;

    @Column(nullable = false)
    private String permitType;

    @Column(nullable = false, length = 1000)
    private String purpose;

    private Double areaSqm;

    @Column(length = 1000)
    private String locationDetails;

    private LocalDate startDate;
    private LocalDate endDate;

    private String contactNumber;
    private String email;

    @Enumerated(EnumType.STRING)
    private PermitStatus status = PermitStatus.PENDING;

    @Column(length = 1000)
    private String adminComment;
}*/