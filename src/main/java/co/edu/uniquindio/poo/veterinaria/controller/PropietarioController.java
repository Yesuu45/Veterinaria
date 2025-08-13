/**
 * Sample Skeleton for 'Popietario.fxml' Controller Class
 */

package co.edu.uniquindio.poo.veterinaria.controller;


import co.edu.uniquindio.poo.veterinaria.model.Mascota;
import co.edu.uniquindio.poo.veterinaria.model.Propietario;
import co.edu.uniquindio.poo.veterinaria.model.Veterinaria;

public class PropietarioController {

    Veterinaria veterinaria;

    public PropietarioController(Veterinaria veterinaria) {
        this.veterinaria = veterinaria;
    }

    public boolean guardarPropietario(Propietario propietario, Mascota mascota) throws Exception {
        return veterinaria.agregarPropietario(propietario, mascota);
    }

}