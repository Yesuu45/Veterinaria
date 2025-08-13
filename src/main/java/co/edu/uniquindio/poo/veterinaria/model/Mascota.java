package co.edu.uniquindio.poo.veterinaria.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Mascota {
    private String nombre ;
    private Especie especie;
    private Propietario propietario;
    private int edad;
    private String idVeterinaria;

}
