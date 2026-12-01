# Modelo de dominio

```mermaid
classDiagram
    Estudiante "1" --> "0..*" RegistroAsistencia
    Estudiante "1" --> "0..*" Nota : actividades
    Estudiante "1" <-- "0..*" Alerta
    class Estudiante {
        codigo
        nombre
        promedio
    }
    class Nota {
        actividad
        valor
    }
    class RegistroAsistencia {
        fecha
        presente
    }
    class Alerta {
        tipo
        fechaGeneracion
    }
```

Nota es un concepto del dominio representado por una entrada en el mapa de actividades del estudiante.
