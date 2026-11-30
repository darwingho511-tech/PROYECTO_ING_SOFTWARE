package co.edu.uniajc.sate.service;

import co.edu.uniajc.sate.factory.AlertaFactory;
import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.util.Optional;

public class GestorAlertas {
    private final EvaluadorInasistencia evaluador = new EvaluadorInasistencia();
    private final AlertaFactory fabrica = new AlertaFactory();

    public Optional<Alerta> procesarEstudiante(Long idAlerta, Estudiante estudiante,
                                               int totalClases, int inasistencias) {
        if (evaluador.evaluarAlertaRoja(totalClases, inasistencias)) {
    return Optional.of(fabrica.crearRoja(idAlerta, estudiante));
}

if (estudiante.getPromedioAcumulado() < 3.0) {
    return Optional.of(fabrica.crearAmarilla(idAlerta, estudiante));
}

return Optional.empty();
    }
}
