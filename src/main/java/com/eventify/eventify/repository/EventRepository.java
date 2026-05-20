package com.eventify.eventify.repository;

import com.eventify.eventify.model.Event;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EventRepository {

    private final List<Event> events = new ArrayList<>();

    public List<Event> findAll() {
        return events;
    }

    public Event save(Event event) {
        events.add(event);
        return event;
    }
}
