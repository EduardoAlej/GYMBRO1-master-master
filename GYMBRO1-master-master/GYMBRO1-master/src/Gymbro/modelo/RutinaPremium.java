package Gymbro.modelo;

public class RutinaPremium extends Rutina {
    private Coach coachAsignado;

    public RutinaPremium(Coach coachAsignado) {
        super("PREMIUM");
        setCoachAsignado(coachAsignado);
    }

    public Coach getCoachAsignado() {
        return coachAsignado;
    }

    public void setCoachAsignado(Coach coachAsignado) {
        if (coachAsignado == null) {
            throw new IllegalArgumentException("El coach asignado no puede ser nulo.");
        }
        this.coachAsignado = coachAsignado;
    }

    @Override
    public void generarRutinaBase() {
        limpiarEjerciciosDelDia();
        if (versionDeRutina % 2 == 0) {
            agregarEjercicioDelDia(new Ejercicio("Press inclinado con mancuernas",
                    "FUERZA", 4, 10, "MEDIO",
                    "PECHO", "ALTA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Jalón al pecho",
                    "MAQUINA", 4, 12, "MEDIO",
                    "ESPALDA", "ALTA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Remo ergómetro",
                    "CARDIO", 3, 18, "MEDIO",
                    "CARDIO", "MEDIA", "NINGUNA"));
        } else {
            agregarEjercicioDelDia(new Ejercicio("Press de pecho en maquina",
                    "MAQUINA", 4, 12, "MEDIO",
                    "PECHO", "ALTA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Remo en polea",
                    "MAQUINA", 4, 12, "MEDIO",
                    "ESPALDA", "ALTA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Bicicleta estacionaria",
                    "CARDIO", 3, 20, "MEDIO",
                    "CARDIO", "MEDIA", "NINGUNA"));
        }
    }

    public void crearRutinaManual(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException("El ejercicio no puede ser nulo.");
        }
        agregarEjercicioDelDia(ejercicio);
    }

    public void generarRutinaConCoach(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }

        limpiarEjerciciosDelDia();

        String condicion = usuario.getDatosFisicos().getCondicionEspecial();

        if (condicion.equalsIgnoreCase("ESPALDA")) {
            agregarEjercicioDelDia(new Ejercicio("Caminata ligera",
                    "CARDIO", 3, 15,
                    "FACIL", "CARDIO", "MEDIA",
                    "ESPALDA"));
            agregarEjercicioDelDia(new Ejercicio("Puente de gluteos",
                    "MOVILIDAD", 3, 12,
                    "FACIL", "PIERNA", "ALTA",
                    "ESPALDA"));
        } else if (condicion.equalsIgnoreCase("RESPIRATORIA")) {
            agregarEjercicioDelDia(new Ejercicio("Bicicleta suave",
                    "CARDIO", 3, 12,
                    "FACIL", "CARDIO", "MEDIA",
                    "RESPIRATORIA"));
            agregarEjercicioDelDia(new Ejercicio("Movilidad articular",
                    "MOVILIDAD", 2, 10,
                    "FACIL", "GENERAL", "MEDIA",
                    "RESPIRATORIA"));
        } else if (condicion.equalsIgnoreCase("RODILLA")) {
            agregarEjercicioDelDia(new Ejercicio("Estiramiento de cuadriceps",
                    "MOVILIDAD", 3, 12,
                    "FACIL", "PIERNA", "ALTA",
                    "RODILLA"));
            agregarEjercicioDelDia(new Ejercicio("Elevacion de talones",
                    "FUERZA", 3, 10,
                    "FACIL", "PIERNA", "ALTA",
                    "RODILLA"));
        } else if (condicion.equalsIgnoreCase("HOMBRO")) {
            agregarEjercicioDelDia(new Ejercicio("Rotaciones de hombro",
                    "MOVILIDAD", 3, 12,
                    "FACIL", "HOMBRO", "ALTA",
                    "HOMBRO"));
            agregarEjercicioDelDia(new Ejercicio("Elevaciones laterales con banda",
                    "FUERZA", 3, 10,
                    "FACIL", "HOMBRO", "ALTA",
                    "HOMBRO"));
        } else if (condicion.equalsIgnoreCase("CODO")) {
            agregarEjercicioDelDia(new Ejercicio("Flexiones de codo con banda",
                    "FUERZA", 3, 12,
                    "FACIL", "BRAZO", "ALTA",
                    "CODO"));
            agregarEjercicioDelDia(new Ejercicio("Estiramiento de triceps",
                    "MOVILIDAD", 3, 10,
                    "FACIL", "BRAZO", "ALTA",
                    "CODO"));
        } else if (condicion.equalsIgnoreCase("CADERA")) {
            agregarEjercicioDelDia(new Ejercicio("Puente de gluteos",
                    "FUERZA", 3, 12,
                    "FACIL", "PIERNA", "ALTA",
                    "CADERA"));
            agregarEjercicioDelDia(new Ejercicio("Estiramiento de cadera",
                    "MOVILIDAD", 3, 10,
                    "FACIL", "PIERNA", "ALTA",
                    "CADERA"));
        } else if (usuario.getObjetivoActual() == ObjetivoUsuario.BAJAR_PESO) {
            agregarEjercicioDelDia(new Ejercicio("Caminata rapida",
                    "CARDIO", 4, 20,
                    "MEDIO", "CARDIO", "ALTA",
                    "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Sentadillas",
                    "FUERZA", 4, 12,
                    "MEDIO", "PIERNA", "ALTA",
                    "NINGUNA"));
        } else if (usuario.getObjetivoActual() == ObjetivoUsuario.GANAR_MASA_MUSCULAR) {
            agregarEjercicioDelDia(new Ejercicio("Press de banca",
                    "FUERZA", 4, 12,
                    "MEDIO", "PECHO", "ALTA",
                    "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Remo con mancuernas",
                    "FUERZA", 4, 12,
                    "MEDIO", "ESPALDA", "ALTA",
                    "NINGUNA"));
        } else if (usuario.getObjetivoActual() == ObjetivoUsuario.RESISTENCIA) {
            agregarEjercicioDelDia(new Ejercicio("Correr en cinta",
                    "CARDIO", 4, 20,
                    "MEDIO", "CARDIO", "ALTA",
                    "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Burpees",
                    "FUERZA", 4, 12,
                    "MEDIO", "GENERAL", "ALTA",
                    "NINGUNA"));
        } else {
            agregarEjercicioDelDia(new Ejercicio("Caminata ligera",
                    "CARDIO", 3, 15,
                    "FACIL", "CARDIO", "MEDIA",
                    "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Flexiones apoyadas",
                    "FUERZA", 3, 10,
                    "FACIL", "PECHO", "MEDIA",
                    "NINGUNA"));
        }
    }

    public void revisarRutinaConCoach() {
        if (ejerciciosDelDia.isEmpty()) {
            throw new IllegalStateException("La rutina no tiene ejercicios para revisar.");
        }

        versionDeRutina++;

        for (Ejercicio ejercicio : ejerciciosDelDia) {
            if (ejercicio.getPrioridad().equals("BAJA")) {
                ejercicio.setPrioridad("MEDIA");
            }

            if (ejercicio.getNivelDelEjercicio().equals("FACIL")) {
                ejercicio.setNivelDelEjercicio("MEDIO");
            }
        }
    }

    @Override
    public String generarResumenDeAsistencia() {
        return "RUTINA PREMIUM\n"
                + "Coach asignado: " + coachAsignado.getNombreDelCoach()
                + "\n" + super.generarResumenDeAsistencia();
    }
}