package co.edu.uniquindio.poo.veterinaria.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class Persona {
    private String nombre ;
    private String id ;
    private String direccion;
    private String telefono;
    private String gmail;

}
