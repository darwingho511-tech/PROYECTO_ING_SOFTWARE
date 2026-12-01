package co.edu.uniajc.sate.controller;

import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.repository.EstudianteRepository;
import co.edu.uniajc.sate.service.GestorAlertas;
import co.edu.uniajc.sate.view.AlertaResponse;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class EstudianteController {
    private final EstudianteRepository repositorio;
    private final GestorAlertas gestor;
    private final AtomicLong secuenciaAlertas = new AtomicLong();

    public EstudianteController(EstudianteRepository repositorio, GestorAlertas gestor) {
        this.repositorio = repositorio;
        this.gestor = gestor;
    }

    public synchronized Optional<AlertaResponse> evaluarEstudiante(
            Long idEstudiante, int totalClases, int inasistencias) {

        if (idEstudiante == null) {
            throw new IllegalArgumentException("Se requiere el ID del estudiante");
        }
        if (totalClases < 0 || inasistencias < 0 || inasistencias > totalClases) {
            throw new IllegalArgumentException("Los datos de asistencia son inválidos");
        }

        return evaluar(buscar(idEstudiante), totalClases, inasistencias);
    }

    public synchronized Optional<AlertaResponse> registrarNota(Long id, String actividad, double nota) {
        Estudiante estudiante = buscar(id);
        estudiante.registrarNota(actividad, nota);
        return guardarYEvaluar(estudiante);
    }

    public synchronized Optional<AlertaResponse> registrarAsistencia(Long id, LocalDate fecha, boolean presente) {
        Estudiante estudiante = buscar(id);
        estudiante.registrarAsistencia(fecha, presente);
        return guardarYEvaluar(estudiante);
    }

    private Estudiante buscar(Long id) {
        return repositorio.buscarEstudiantePorId(id)
                .orElseThrow(() -> new NoSuchElementException("Estudiante no encontrado: " + id));
    }

    private Optional<AlertaResponse> guardarYEvaluar(Estudiante estudiante) {
        repositorio.guardar(estudiante);
        return evaluar(estudiante, estudiante.totalClases(), estudiante.inasistencias());
    }

    private Optional<AlertaResponse> evaluar(Estudiante estudiante, int clases, int faltas) {
        return gestor.procesarEstudiante(secuenciaAlertas.incrementAndGet(), estudiante, clases, faltas)
                .map(AlertaResponse::desde);
    }
}
