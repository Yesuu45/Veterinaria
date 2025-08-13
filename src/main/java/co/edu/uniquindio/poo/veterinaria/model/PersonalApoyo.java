package co.edu.uniquindio.poo.veterinaria.model;

import lombok.Getter;
import lombok.Setter;

import java.util.LinkedList;

@Getter
@Setter


public class PersonalApoyo extends Persona{
    private String IdTrabajo;
    private LinkedList<Cita> citas;
}
