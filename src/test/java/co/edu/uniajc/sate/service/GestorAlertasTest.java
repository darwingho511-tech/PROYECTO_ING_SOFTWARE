package co.edu.uniajc.sate.service;

import co.edu.uniajc.sate.model.Alerta;
import co.edu.uniajc.sate.model.Estudiante;
import java.util.Optional;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestorAlertasTest {
    private final GestorAlertas gestor = new GestorAlertas();

    private Optional<Alerta> evaluar(double promedio, int inasistencias) {
        Estudiante estudiante = new Estudiante(1L, "S001", "Ana", promedio);
        return gestor.procesarEstudiante(1L, estudiante, 20, inasistencias);
    }

    @Test
    void generaAmarillaConPromedioInferiorATres() {
        assertEquals("AMARILLA", evaluar(2.9, 0).orElseThrow().getTipoAlerta());
    }

    @Test
    void promedioExactamenteTresQuedaSinAlertaConAsistenciaCompleta() {
        assertTrue(evaluar(3.0, 0).isEmpty());
    }

    @Test
    void quincePorCientoExactoQuedaSinAlertaConBuenPromedio() {
        assertTrue(evaluar(4.0, 3).isEmpty());
    }

    @Test
    void generaRojaAlSuperarElQuincePorCientoDeInasistencia() {
        assertEquals("ROJA", evaluar(4.0, 4).orElseThrow().getTipoAlerta());
    }

    @Test
    void priorizaRojaCuandoCoincidenAmbasCondiciones() {
        assertEquals("ROJA", evaluar(2.9, 4).orElseThrow().getTipoAlerta());
    }
}
