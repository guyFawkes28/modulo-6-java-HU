package com.eventify.eventify.repository;

import com.eventify.eventify.model.Venue;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VenueRepository {




    private final List<Venue> venues = new ArrayList<>();

    public List<Venue> findAll() {
        return venues;
    }

    public Venue save(Venue venue) {
        venues.add(venue);
        return venue;
    }
}
