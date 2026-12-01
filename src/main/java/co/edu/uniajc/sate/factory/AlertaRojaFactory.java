package co.edu.uniajc.sate.factory;

import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.service.EvaluadorInasistencia;
import java.time.LocalDateTime;

public class AlertaRojaFactory extends AlertaFactory {
    private final EvaluadorInasistencia evaluador = new EvaluadorInasistencia();

    @Override
    protected boolean aplica(Estudiante estudiante, int clases, int faltas) {
        return evaluador.evaluarAlertaRoja(clases, faltas);
    }

    @Override
    protected Alerta crear(Long id, Estudiante estudiante) {
        return new Alerta(id, estudiante, "ROJA", LocalDateTime.now());
    }
}
