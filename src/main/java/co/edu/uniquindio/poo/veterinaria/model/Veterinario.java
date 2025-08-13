package co.edu.uniquindio.poo.veterinaria.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Veterinario extends Persona {
    private String numLicencia;
    private Especialidad especialidad;

}
