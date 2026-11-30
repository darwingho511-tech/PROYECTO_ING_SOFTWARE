package co.edu.uniajc.sate.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EvaluadorInasistenciaTest {
    private final EvaluadorInasistencia evaluador = new EvaluadorInasistencia();

    @Test
    void noActivaAlertaCuandoLaInasistenciaEsDelQuincePorCiento() {
        assertFalse(evaluador.evaluarAlertaRoja(20, 3));
    }

    @Test
    void activaAlertaCuandoLaInasistenciaSuperaElQuincePorCiento() {
        assertTrue(evaluador.evaluarAlertaRoja(20, 4));
    }
    
    @Test
void noActivaAlertaPorInasistenciaCuandoNoHayClases() {
    assertFalse(evaluador.evaluarAlertaRoja(0, 0));
}

    @Test
void noActivaAlertaPorInasistenciaCuandoNoHayClases() {
    assertFalse(evaluador.evaluarAlertaRoja(0, 0));
}
    
}
