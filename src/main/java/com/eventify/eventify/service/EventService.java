package com.eventify.eventify.service;


import com.eventify.eventify.exception.BadRequestException;
import com.eventify.eventify.model.Event;
import com.eventify.eventify.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public List<Event> getAll() {
        return repository.findAll();
    }

    public Event create(Event event) {

        if (event.getNombre() == null || event.getNombre().isBlank()) {
            throw new BadRequestException("El nombre no puede estar vacío");
        }

        return repository.save(event);
    }
}
