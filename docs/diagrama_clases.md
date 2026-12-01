# Clases de la evaluación académica

```mermaid
classDiagram
    AlertaHttpServer --> EstudianteController
    EstudianteController --> EstudianteRepository
    EstudianteRepository <|.. EstudianteRepositoryEnMemoria
    EstudianteRepositoryEnMemoria o-- Estudiante
    Estudiante "1" *-- "0..*" RegistroAsistencia
    EstudianteController --> GestorAlertas
    EstudianteController --> AlertaResponse
    GestorAlertas o-- AlertaFactory
    AlertaFactory <|-- AlertaRojaFactory
    AlertaFactory <|-- AlertaAmarillaFactory
    AlertaRojaFactory --> EvaluadorInasistencia
    AlertaFactory ..> Alerta
    Alerta --> Estudiante
    class EstudianteRepository {
        <<interface>>
        +guardar(estudiante)
        +buscarEstudiantePorId(id)
    }
    class AlertaFactory {
        <<abstract>>
        +evaluar(id, estudiante, clases, faltas)
        #crear(id, estudiante)
    }
```

Cada creador concreto implementa crear y su condición de aplicación.
