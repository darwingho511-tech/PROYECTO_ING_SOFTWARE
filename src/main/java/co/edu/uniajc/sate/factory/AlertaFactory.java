package co.edu.uniajc.sate.factory;

import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.util.Optional;

public abstract class AlertaFactory {
    public Optional<Alerta> evaluar(Long id, Estudiante estudiante, int clases, int faltas) {
        if (aplica(estudiante, clases, faltas)) {
            return Optional.of(crear(id, estudiante));
        }
        return Optional.empty();
    }

    protected abstract boolean aplica(Estudiante estudiante, int clases, int faltas);

    protected abstract Alerta crear(Long id, Estudiante estudiante);
}
