package com.eventify.eventify.config;


import com.eventify.eventify.model.Event;
import com.eventify.eventify.repository.EventRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeederConfig {

    @Bean
    public Boolean seedData(EventRepository repository) {

        repository.save(
                new Event(
                        1L,
                        "Spring Boot Conf",
                        "2026-06-15",
                        "Evento de tecnología"
                )
        );

        return true;
    }






}
