package com.eventify.eventify.controller;


import com.eventify.eventify.model.Venue;
import com.eventify.eventify.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService service;

    public VenueController(VenueService service) {
        this.service = service;
    }

    @Operation(summary = "Listar venues")
    @GetMapping
    public List<Venue> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Crear venue")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Venue create(@RequestBody Venue venue) {
        return service.create(venue);
    }







}
