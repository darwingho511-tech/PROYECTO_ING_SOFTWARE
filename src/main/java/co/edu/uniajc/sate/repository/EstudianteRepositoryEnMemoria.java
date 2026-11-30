package co.edu.uniajc.sate.repository;

import co.edu.uniajc.sate.model.Estudiante;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class EstudianteRepositoryEnMemoria implements EstudianteRepository {
    private final Map<Long, Estudiante> estudiantes = new ConcurrentHashMap<>();

    @Override
    public void guardar(Estudiante estudiante) {
        estudiantes.put(estudiante.getIdEstudiante(), estudiante);
    }

    @Override
    public Optional<Estudiante> buscarEstudiantePorId(Long idEstudiante) {
        return Optional.ofNullable(estudiantes.get(idEstudiante));
    }
}
