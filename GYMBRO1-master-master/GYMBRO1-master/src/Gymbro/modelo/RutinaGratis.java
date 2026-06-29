package Gymbro.modelo;

public class RutinaGratis extends Rutina{
    public RutinaGratis() {
        super("GRATIS");
    }
    @Override
    public void generarRutinaBase() {
        limpiarEjerciciosDelDia();

        if (versionDeRutina % 2 == 0) {
            agregarEjercicioDelDia(new Ejercicio("Zancadas",
                    "FUERZA", 3, 12, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Plancha",
                    "FUERZA", 3, 30, "FACIL",
                    "ABDOMEN", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Bicicleta estática suave",
                    "CARDIO", 3, 15, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        } else {
            agregarEjercicioDelDia(new Ejercicio("Sentadillas",
                    "FUERZA", 3, 12, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Flexiones",
                    "FUERZA", 3, 10, "FACIL",
                    "PECHO", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Caminata",
                    "CARDIO", 3, 15, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        }
    }
    public void crearRutinaManual(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException("El ejercicio no puede ser nulo.");
        }
        agregarEjercicioDelDia(ejercicio);
    }
    @Override
    public String generarResumenDeAsistencia() {
        return "RUTINA GRATIS\n" + super.generarResumenDeAsistencia();
    }
}
