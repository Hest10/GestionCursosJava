package entidades;

/** Representa las calificaciones de una inscripción de un alumno en un curso. */
public class Calificacion {
    private int idInscripcion;
    private Double parcial1;
    private Double parcial2;
    private Double recuperatorio1;
    private Double recuperatorio2;
    private String estado;

    public Calificacion(int idInscripcion, Double parcial1, Double parcial2,
            Double recuperatorio1, Double recuperatorio2, String estado) {
        this.idInscripcion = idInscripcion;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.recuperatorio1 = recuperatorio1;
        this.recuperatorio2 = recuperatorio2;
        this.estado = estado;
    }

    public int getIdInscripcion() { return idInscripcion; }
    public Double getParcial1() { return parcial1; }
    public Double getParcial2() { return parcial2; }
    public Double getRecuperatorio1() { return recuperatorio1; }
    public Double getRecuperatorio2() { return recuperatorio2; }
    public String getEstado() { return estado; }
}
