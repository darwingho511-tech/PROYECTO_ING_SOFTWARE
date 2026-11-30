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
    void generaRojaPorPromedioBajoAunqueAsistaASiempre() {
        assertEquals("ROJA", evaluar(2.9, 0).orElseThrow().getTipoAlerta());
    }

    @Test
    void mantieneAmarillaConQuincePorCientoDeInasistencia() {
        assertEquals("AMARILLA", evaluar(3.2, 3).orElseThrow().getTipoAlerta());
    }

    @Test
    void priorizaRojaCuandoLaInasistenciaSuperaElLimite() {
        assertEquals("ROJA", evaluar(3.2, 4).orElseThrow().getTipoAlerta());
    }

    @Test
    void noGeneraAlertaConBuenPromedioYAsistenciaCompleta() {
        assertTrue(evaluar(4.2, 0).isEmpty());
    }
}
