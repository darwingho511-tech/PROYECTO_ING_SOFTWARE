package co.edu.uniajc.sate.factory;

import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.time.LocalDateTime;

public class AlertaAmarillaFactory extends AlertaFactory {
    @Override
    protected boolean aplica(Estudiante estudiante, int clases, int faltas) {
        return estudiante.getPromedioAcumulado() < 3.0;
    }

    @Override
    protected Alerta crear(Long id, Estudiante estudiante) {
        return new Alerta(id, estudiante, "AMARILLA", LocalDateTime.now());
    }
}
