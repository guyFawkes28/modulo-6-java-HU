package com.eventify.eventify.service;

import com.eventify.eventify.exception.BadRequestException;
import com.eventify.eventify.model.Event;
import com.eventify.eventify.repository.EventRepository;
import com.eventify.eventify.service.EventService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class EventServiceTest {

    private final EventRepository repository =
            Mockito.mock(EventRepository.class);

    private final EventService service =
            new EventService(repository);

    @Test
    void shouldCreateEventSuccessfully() {

        Event event = new Event(
                1L,
                "JavaConf",
                "2026-05-01",
                "Evento Java"
        );

        Mockito.when(repository.save(event)).thenReturn(event);

        Event result = service.create(event);

        Assertions.assertEquals("JavaConf", result.getNombre());
    }

    @Test
    void shouldThrowExceptionWhenNameIsEmpty() {

        Event event = new Event(
                1L,
                "",
                "2026-05-01",
                "Evento"
        );

        Assertions.assertThrows(
                BadRequestException.class,
                () -> service.create(event)
        );
    }
}