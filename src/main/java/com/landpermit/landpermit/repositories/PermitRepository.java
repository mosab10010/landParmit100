
package com.landpermit.landpermit.repositories;


import com.landpermit.landpermit.entities.Permit;
import com.landpermit.landpermit.enums.PermitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;


public interface PermitRepository extends JpaRepository<Permit, Long> {
    List<Permit> findByCreatedByOrderByCreatedAtDesc(String createdBy);
    List<Permit> findAllByStatusOrderByCreatedAtDesc(PermitStatus status);
}