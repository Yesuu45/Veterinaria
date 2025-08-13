package co.edu.uniquindio.poo.veterinaria.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.LinkedList;

@Getter
@Setter
@ToString

public class Propietario  extends Persona{
    private LinkedList<Mascota> mascotas;
}
