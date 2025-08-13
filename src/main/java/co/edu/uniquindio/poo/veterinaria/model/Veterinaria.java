package co.edu.uniquindio.poo.veterinaria.model;

import lombok.*;

import java.util.LinkedList;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class Veterinaria {
    private static Veterinaria instancia;
    private String nombre;
    private String direccion;
    private String telefono;
    private String rut;
    private LinkedList<Persona> personas;
    private LinkedList<Mascota> mascotas;
    private LinkedList<Cita> citas;


    public static Veterinaria getInstance() {
        if (instancia == null) {
            instancia = new Veterinaria();
            instancia.personas = new LinkedList<>();
            instancia.mascotas = new LinkedList<>();
            instancia.citas = new LinkedList<>();
        }
        return instancia;
    }

    public boolean agregarPropietario(Propietario propietario, Mascota mascota) throws Exception {
        validarDatos(propietario, mascota);
        validarUsuario(propietario.getId());
        validarMacota(mascota.getIdVeterinaria());
        Persona nuevoPropietario = Persona.builder()
                .nombre(propietario.getNombre())
                .id(propietario.getId())
                .direccion(propietario.getDireccion())
                .telefono(propietario.getTelefono())
                .gmail(propietario.getGmail())
                .build();

        mascota.setPropietario(propietario);
        if (propietario.getMascotas() == null) {
            propietario.setMascotas(new LinkedList<>());
        }
        propietario.getMascotas().add(mascota);
        personas.add(nuevoPropietario);
        mascotas.add(mascota);
        System.out.println("Se agrego un propietario");
        return true;
    }


    public boolean eliminarPropietario(Propietario propietario) throws Exception {
        if (personas.contains(propietario)) {
            personas.remove(propietario);
            System.out.println("Se elimino un propietario");
        }
        return true;
    }

    public boolean actualizarPropietario(Propietario propietario) throws Exception {
        if (personas.contains(propietario)) {
            personas.remove(propietario);
            personas.add(propietario);
            System.out.println("Se actualizo un propietario");
        }
        return true;
    }

    public boolean verificarPropietario(Propietario propietario) {
        return personas.contains(propietario);
    }






    public void validarDatos(Persona persona, Mascota mascota) throws Exception {

        if (persona.getNombre().isEmpty() || persona.getNombre().isBlank() || persona.getNombre().equals("") || persona.getNombre() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (persona.getId().isEmpty() || persona.getId().isBlank() || persona.getId().equals("") || persona.getId() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (persona.getGmail().isEmpty() || persona.getGmail().isBlank() || persona.getGmail().equals("") || persona.getGmail() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (persona.getDireccion().isEmpty() || persona.getDireccion().isBlank() || persona.getDireccion().equals("") || persona.getDireccion() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (mascota.getNombre().isEmpty() || mascota.getNombre().isBlank() || mascota.getNombre().equals("") || mascota.getNombre() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (mascota.getEdad() < 0) {
            throw new Exception("la edad no puede ser negativa");
        }

        if (mascota.getEspecie() == null) {
            throw new Exception("por favor llene todos los campos");
        }

        if (mascota.getIdVeterinaria().isEmpty() || mascota.getIdVeterinaria().isBlank() || mascota.getIdVeterinaria().equals("") || mascota.getIdVeterinaria() == null) {
            throw new Exception("por favor llene todos los campos");
        }
    }

    private void validarUsuario(String id) throws Exception {
        for (Persona p : personas) {
            if (p.getId().equals(id)) {
                throw new Exception("el propietario ya existe");
            }
        }
    }

    private void validarMacota(String idVeterinaria) throws Exception {
        for (Mascota m : mascotas) {
            if (m.getIdVeterinaria().equals(idVeterinaria)) {
                throw new Exception("la mascota ya existe");
            }
        }

    }

    public void validarCita(Cita cita) throws Exception {
        if (citas.contains(cita)) {
            throw new Exception("la cita ya existe");
        }
    }

    public void agregarCita(Cita cita) throws Exception {
        validarCita(cita);
        citas.add(cita);
        System.out.println("Se agrego una cita");
    }

    public void eliminarCita(Cita cita) throws Exception {
        if (citas.contains(cita)) {
            citas.remove(cita);
            System.out.println("Se elimino una cita");
        } else {
            throw new Exception("la cita no existe");
        }
    }

    public Cita bucarCita(Cita cita) {
        for (Cita c : citas) {
            if (cita.getId().equals(c.getId())) {
                return c;
            }
        }
        return null;
    }

}