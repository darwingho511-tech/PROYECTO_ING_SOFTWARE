package co.edu.uniajc.sate.model;

import java.time.LocalDateTime;

public class Alerta {
    private final Long idAlerta;
    private final Estudiante estudiante;
    private final String tipoAlerta;
    private final LocalDateTime fechaGeneracion;

    public Alerta(Long idAlerta, Estudiante estudiante, String tipoAlerta,
                  LocalDateTime fechaGeneracion) {
        this.idAlerta = idAlerta;
        this.estudiante = estudiante;
        this.tipoAlerta = tipoAlerta;
        this.fechaGeneracion = fechaGeneracion;
    }

    public Long getIdAlerta() {
        return idAlerta;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public String getTipoAlerta() {
        return tipoAlerta;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }
}
