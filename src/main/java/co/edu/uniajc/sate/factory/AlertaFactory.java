package co.edu.uniajc.sate.factory;

import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.time.LocalDateTime;

public class AlertaFactory {

    public Alerta crearRoja(Long idAlerta, Estudiante estudiante) {
        return crear(idAlerta, estudiante, "ROJA");
    }

    public Alerta crearAmarilla(Long idAlerta, Estudiante estudiante) {
        return crear(idAlerta, estudiante, "AMARILLA");
    }

    private Alerta crear(Long idAlerta, Estudiante estudiante, String tipo) {
        return new Alerta(idAlerta, estudiante, tipo, LocalDateTime.now());
    }
}
