package co.edu.uniajc.sate.service;

import co.edu.uniajc.sate.factory.AlertaFactory;
import co.edu.uniajc.sate.factory.AlertaRojaFactory;
import co.edu.uniajc.sate.factory.AlertaAmarillaFactory;
import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.util.List;
import java.util.Optional;

public class GestorAlertas {
    private final List<AlertaFactory> reglas;

    public GestorAlertas() {
        this(List.of(new AlertaRojaFactory(), new AlertaAmarillaFactory()));
    }

    public GestorAlertas(List<AlertaFactory> reglas) {
        this.reglas = List.copyOf(reglas);
    }

    public Optional<Alerta> procesarEstudiante(Long id, Estudiante estudiante, int clases, int faltas) {
        return reglas.stream().map(regla -> regla.evaluar(id, estudiante, clases, faltas))
                .flatMap(Optional::stream).findFirst();
    }
}
