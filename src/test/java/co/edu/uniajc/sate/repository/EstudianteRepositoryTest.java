package co.edu.uniajc.sate.repository;

import co.edu.uniajc.sate.model.Estudiante;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EstudianteRepositoryTest {
    private final EstudianteRepository repositorio = new EstudianteRepositoryEnMemoria();

    @Test
    void encuentraAlEstudianteGuardadoPorSuId() {
        Estudiante estudiante = new Estudiante(1L, "S001", "Ana", 4.2);
        repositorio.guardar(estudiante);

        Estudiante encontrado = repositorio.buscarEstudiantePorId(1L).orElseThrow();

        assertEquals("S001", encontrado.getCodigo());
    }

    @Test
    void devuelveVacioCuandoElIdNoExiste() {
        repositorio.guardar(new Estudiante(1L, "S001", "Ana", 4.2));

        assertTrue(repositorio.buscarEstudiantePorId(99L).isEmpty());
    }
}
