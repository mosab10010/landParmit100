
package com.landpermit.landpermit.dto;


import com.landpermit.landpermit.enums.PermitType;
import jakarta.validation.constraints.*;
import java.time.*;


public record PermitDTO(
        @NotBlank String applicantName,
        @NotBlank String nationalIdOrCr,
        @NotNull PermitType permitType,
        @NotBlank String purpose,
        @NotNull @Positive Double area,
        @NotBlank String locationDetails,
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        @NotBlank String contactNumber,
        @Email @NotBlank String email
) {}