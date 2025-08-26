package com.landpermit.landpermit.controllers;

import com.landpermit.landpermit.entities.Attachment;
import com.landpermit.landpermit.repositories.AttachmentRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {
    private final AttachmentRepository attRepo;

    public AttachmentController(AttachmentRepository attRepo) {
        this.attRepo = attRepo;
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {
        Optional<Attachment> oa = attRepo.findById(id);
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