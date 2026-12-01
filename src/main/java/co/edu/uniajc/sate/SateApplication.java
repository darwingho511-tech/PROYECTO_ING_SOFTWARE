package co.edu.uniajc.sate;

import co.edu.uniajc.sate.controller.EstudianteController;
import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.repository.EstudianteRepository;
import co.edu.uniajc.sate.repository.EstudianteRepositoryEnMemoria;
import co.edu.uniajc.sate.service.GestorAlertas;
import co.edu.uniajc.sate.view.AlertaResponse;

public class SateApplication {
    public static void main(String[] args) {
        EstudianteRepository repositorio = new EstudianteRepositoryEnMemoria();
        EstudianteController controlador =
                new EstudianteController(repositorio, new GestorAlertas());

        Estudiante estudiante = new Estudiante(1L, "S001", "Ana", 3.2);
        repositorio.guardar(estudiante);

        int totalClases = 20;
        int inasistencias = 4;

        String resultado = controlador
                .evaluarEstudiante(estudiante.getIdEstudiante(), totalClases, inasistencias)
                .map(AlertaResponse::tipoAlerta)
                .orElse("SIN ALERTA");

        System.out.println(estudiante.getNombre() + " - Resultado: " + resultado);
    }
}
