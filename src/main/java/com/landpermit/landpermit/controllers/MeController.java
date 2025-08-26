package com.landpermit.landpermit.controllers;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/me")
public class MeController {
    @GetMapping
    public Map<String, Object> me() {
        return Map.of(
                "username", "anonymous",
                "roles", List.of("USER"));
    }
}