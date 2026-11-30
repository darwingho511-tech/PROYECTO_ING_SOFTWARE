package co.edu.uniajc.sate.model;

import java.time.LocalDate;

public class RegistroAsistencia {
    private final Long idRegistro;
    private final Estudiante estudiante;
    private final LocalDate fechaClase;
    private final boolean esPresente;

    public RegistroAsistencia(Long idRegistro, Estudiante estudiante,
                              LocalDate fechaClase, boolean esPresente) {
        this.idRegistro = idRegistro;
        this.estudiante = estudiante;
        this.fechaClase = fechaClase;
        this.esPresente = esPresente;
    }

    public Long getIdRegistro() {
        return idRegistro;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public LocalDate getFechaClase() {
        return fechaClase;
    }

    public boolean esPresente() {
        return esPresente;
    }
}
