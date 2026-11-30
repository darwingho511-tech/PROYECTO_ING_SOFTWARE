package co.edu.uniajc.sate.controller;

import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.repository.EstudianteRepository;
import co.edu.uniajc.sate.service.GestorAlertas;
import co.edu.uniajc.sate.view.AlertaResponse;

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

    public Optional<AlertaResponse> evaluarEstudiante(
            Long idEstudiante, int totalClases, int inasistencias) {

        if (idEstudiante == null) {
            throw new IllegalArgumentException("Se requiere el ID del estudiante");
        }
        if (totalClases < 0 || inasistencias < 0 || inasistencias > totalClases) {
            throw new IllegalArgumentException("Los datos de asistencia son inválidos");
        }

        Estudiante estudiante = repositorio.buscarEstudiantePorId(idEstudiante)
                .orElseThrow(() -> new NoSuchElementException(
                        "Estudiante no encontrado: " + idEstudiante));

        return gestor.procesarEstudiante(
                        secuenciaAlertas.incrementAndGet(), estudiante, totalClases, inasistencias)
                .map(AlertaResponse::desde);
    }
}
