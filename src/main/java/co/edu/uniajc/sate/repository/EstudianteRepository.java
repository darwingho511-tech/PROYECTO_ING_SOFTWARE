package co.edu.uniajc.sate.repository;

import co.edu.uniajc.sate.model.Estudiante;
import java.util.Optional;

public interface EstudianteRepository {
    void guardar(Estudiante estudiante);

    Optional<Estudiante> buscarEstudiantePorId(Long idEstudiante);
}
