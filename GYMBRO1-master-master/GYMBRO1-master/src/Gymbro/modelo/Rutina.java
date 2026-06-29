package Gymbro.modelo;

import java.util.ArrayList;

public abstract class Rutina {
    protected String tipoDeRutina;
    protected ArrayList<String> diasDeEntrenamiento;
    protected ArrayList<Ejercicio> ejerciciosDelDia;
    protected ArrayList<String> diasAsistidos;
    protected ArrayList<String> diasCumplidos;
    protected ArrayList<String> diasNoCumplidos;
    protected int versionDeRutina;

    public Rutina(String tipoDeRutina) {
        setTipoDeRutina(tipoDeRutina);
        this.diasDeEntrenamiento = new ArrayList<>();
        this.ejerciciosDelDia = new ArrayList<>();
        this.diasAsistidos = new ArrayList<>();
        this.diasCumplidos = new ArrayList<>();
        this.diasNoCumplidos = new ArrayList<>();
        this.versionDeRutina = 1;
    }

    public String getTipoDeRutina() {
        return tipoDeRutina;
    }

    public void setTipoDeRutina(String tipoDeRutina) {
        if (tipoDeRutina == null || tipoDeRutina.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de rutina no puede estar vacio.");
        }
        this.tipoDeRutina = tipoDeRutina.trim().toUpperCase();
    }

    public ArrayList<String> getDiasDeEntrenamiento() {
        return diasDeEntrenamiento;
    }

    public ArrayList<Ejercicio> getEjerciciosDelDia() {
        return ejerciciosDelDia;
    }

    public ArrayList<String> getDiasAsistidos() {
        return diasAsistidos;
    }

    public ArrayList<String> getDiasCumplidos() {
        return diasCumplidos;
    }

    public ArrayList<String> getDiasNoCumplidos() {
        return diasNoCumplidos;
    }

    public int getVersionDeRutina() {
        return versionDeRutina;
    }

    public void setVersionDeRutina(int versionDeRutina) {
        if (versionDeRutina <= 0) {
            throw new IllegalArgumentException("La version de rutina debe ser mayor a 0.");
        }
        this.versionDeRutina = versionDeRutina;
    }

    public void agregarDiaDeEntrenamiento(String dia) {
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia de entrenamiento no puede estar vacio.");
        }

        String diaMayus = dia.trim().toUpperCase();

        if (!diaMayus.equals("LUNES") &&
                !diaMayus.equals("MARTES") &&
                !diaMayus.equals("MIERCOLES") &&
                !diaMayus.equals("JUEVES") &&
                !diaMayus.equals("VIERNES") &&
                !diaMayus.equals("SABADO") &&
                !diaMayus.equals("DOMINGO")) {
            throw new IllegalArgumentException("El dia ingresado no es valido.");
        }

        if (!diasDeEntrenamiento.contains(diaMayus)) {
            diasDeEntrenamiento.add(diaMayus);
        }
    }

    public void agregarEjercicioDelDia(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException("El ejercicio no puede ser nulo.");
        }
        ejerciciosDelDia.add(ejercicio);
    }

    public void limpiarEjerciciosDelDia() {
        ejerciciosDelDia.clear();
    }

    public void registrarAsistencia(String dia) {
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia de asistencia no puede estar vacio.");
        }

        String diaMayus = dia.trim().toUpperCase();

        if (!diasDeEntrenamiento.contains(diaMayus)) {
            throw new IllegalArgumentException("Ese dia no esta dentro de los dias de entrenamiento seleccionados.");
        }

        if (!diasAsistidos.contains(diaMayus)) {
            diasAsistidos.add(diaMayus);
        }
    }

    public void registrarCumplimiento(String dia, boolean cumplio) {
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia no puede estar vacio.");
        }

        String diaMayus = dia.trim().toUpperCase();

        if (!diasDeEntrenamiento.contains(diaMayus)) {
            throw new IllegalArgumentException("Ese dia no pertenece a la rutina del usuario.");
        }

        if (cumplio) {
            if (!diasCumplidos.contains(diaMayus)) {
                diasCumplidos.add(diaMayus);
            }
            diasNoCumplidos.remove(diaMayus);
        } else {
            if (!diasNoCumplidos.contains(diaMayus)) {
                diasNoCumplidos.add(diaMayus);
            }
            diasCumplidos.remove(diaMayus);
        }
    }

    public String generarResumenDeAsistencia() {
        ArrayList<String> diasNoAsistidos = new ArrayList<>();
        for (String dia : diasDeEntrenamiento) {
            if (!diasAsistidos.contains(dia)) {
                diasNoAsistidos.add(dia);
            }
        }

        return "Tipo de rutina: " + tipoDeRutina
                + "\nVersion de rutina: " + versionDeRutina
                + "\nDias de entrenamiento: " + diasDeEntrenamiento
                + "\nDias asistidos: " + diasAsistidos
                + "\nDias no asistidos: " + diasNoAsistidos
                + "\nDias cumplidos: " + diasCumplidos
                + "\nDias no cumplidos: " + diasNoCumplidos;
    }

    public abstract void generarRutinaBase();
}