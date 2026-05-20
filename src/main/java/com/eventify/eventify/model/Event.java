package com.eventify.eventify.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {

    private Long id;
    private String nombre;
    private String fecha;
    private String descripcion;
}
