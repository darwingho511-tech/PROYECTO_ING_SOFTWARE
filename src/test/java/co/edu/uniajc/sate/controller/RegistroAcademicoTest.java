package co.edu.uniajc.sate.controller;

import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.repository.EstudianteRepositoryEnMemoria;
import co.edu.uniajc.sate.service.GestorAlertas;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistroAcademicoTest {
    private final EstudianteRepositoryEnMemoria repositorio = new EstudianteRepositoryEnMemoria();
    private final EstudianteController api = new EstudianteController(repositorio, new GestorAlertas());
    private final LocalDate fecha = LocalDate.of(2026, 11, 30);

    RegistroAcademicoTest() {
        repositorio.guardar(new Estudiante(1L, "S001", "Ana", 3.2));
    }

    @Test
    void reevaluarAlGuardarYCorregirUnaAsistencia() {
        assertEquals("AMARILLA", api.registrarNota(1L, "parcial", 2.9).orElseThrow().tipoAlerta());
        assertEquals("ROJA", api.registrarAsistencia(1L, fecha, false).orElseThrow().tipoAlerta());
        assertEquals("AMARILLA", api.registrarAsistencia(1L, fecha, true).orElseThrow().tipoAlerta());
        assertEquals(1, repositorio.buscarEstudiantePorId(1L).orElseThrow().totalClases());
    }

    @Test
    void recalcularPromedioAlReemplazarUnaNota() {
        api.registrarNota(1L, "a", 2.0);
        assertTrue(api.registrarNota(1L, "b", 4.0).isEmpty());
        assertEquals("AMARILLA", api.registrarNota(1L, "b", 3.0).orElseThrow().tipoAlerta());
        assertEquals(2.5, repositorio.buscarEstudiantePorId(1L).orElseThrow().getPromedioAcumulado());
    }

    @Test
    void notaInvalidaConservaElPromedioInicial() {
        assertThrows(IllegalArgumentException.class, () -> api.registrarNota(1L, "a", Double.NaN));
        assertEquals(3.2, repositorio.buscarEstudiantePorId(1L).orElseThrow().getPromedioAcumulado());
    }
}
