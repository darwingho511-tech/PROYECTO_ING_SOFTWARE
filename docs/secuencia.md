# Registro de una nota y evaluación

```mermaid
sequenceDiagram
    actor D as Docente
    participant H as API HTTP
    participant C as EstudianteController
    participant R as Repository
    participant G as GestorAlertas
    D->>H: POST /api/notas
    H->>C: registrarNota(id, actividad, nota)
    C->>R: buscarEstudiantePorId(id)
    R-->>C: Estudiante
    C->>C: Actualizar nota del estudiante
    C->>R: guardar(estudiante)
    C->>G: procesarEstudiante(idAlerta, estudiante, clases, faltas)
    G->>G: Evaluar creadores en orden de prioridad
    G-->>C: Optional de Alerta
    C-->>H: Optional de AlertaResponse
    H-->>D: HTTP 200 con resultado JSON
```
