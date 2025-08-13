package co.edu.uniquindio.poo.veterinaria.model;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class Cita {
    private PersonalApoyo personalApoyo;
    private Veterinario veterinario;
    private Mascota mascota;
    private LocalDateTime fecha;
    private String id;
    private String observaciones;

}
