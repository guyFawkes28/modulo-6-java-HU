package com.eventify.eventify.service;

import com.eventify.eventify.model.Venue;
import com.eventify.eventify.repository.VenueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {

    private final VenueRepository repository;

    public VenueService(VenueRepository repository) {
        this.repository = repository;
    }

    public List<Venue> getAll() {
        return repository.findAll();
    }

    public Venue create(Venue venue) {
        return repository.save(venue);
    }
}
