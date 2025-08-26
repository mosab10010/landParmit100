

package com.landpermit.landpermit.repositories;


import com.landpermit.landpermit.entities.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AttachmentRepository extends JpaRepository<Attachment, Long> { }