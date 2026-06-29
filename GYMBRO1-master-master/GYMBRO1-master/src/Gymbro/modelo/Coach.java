package Gymbro.modelo;

import Gymbro.logica.AjustadorNivelRutina;
import Gymbro.logica.GestorRutinas;

public class Coach {
    private String nombreDelCoach;
    private String especialidadDelCoach;

    public Coach(String nombreDelCoach, String especialidadDelCoach) {
        setNombreDelCoach(nombreDelCoach);
        setEspecialidadDelCoach(especialidadDelCoach);
    }

    public String getNombreDelCoach() {
        return nombreDelCoach;
    }

    public void setNombreDelCoach(String nombreDelCoach) {
        if (nombreDelCoach == null || nombreDelCoach.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del coach no puede estar vacio.");
        }
        this.nombreDelCoach = nombreDelCoach.trim();
    }

    public String getEspecialidadDelCoach() {
        return especialidadDelCoach;
    }

    public void setEspecialidadDelCoach(String especialidadDelCoach) {
        if (especialidadDelCoach == null || especialidadDelCoach.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad del coach no puede estar vacia.");
        }
        this.especialidadDelCoach = especialidadDelCoach.trim().toUpperCase();
    }

    public String generarSugerencia(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }

        String objetivo = usuario.getObjetivoActual().toString();
        String condicion = usuario.getDatosFisicos().getCondicionEspecial();

        return "Coach " + nombreDelCoach
                + ": se recomienda una rutina orientada a "
                + objetivo
                + " tomando en cuenta la condicion especial: "
                + condicion + ".";
    }

    public String revisarRutina(Rutina rutina) {
        if (rutina == null) {
            throw new IllegalArgumentException("La rutina no puede ser nula.");
        }

        return "El coach ha revisado la rutina de tipo: " + rutina.getTipoDeRutina()
                + " y recomienda mantener una prioridad equilibrada en los ejercicios.";
    }

    @Override
    public String toString() {
        return "Nombre del coach: " + nombreDelCoach
                + "\nEspecialidad del coach: " + especialidadDelCoach;
    }
}