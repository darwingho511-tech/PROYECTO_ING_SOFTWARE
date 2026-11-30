# ADR-0002 — Uso de Repository y Factory en SATE-UNIAJC

**Estado:** Aceptada  
**Equipo:** System 4

## Contexto

Para evaluar a un estudiante, el controlador necesita encontrarlo por su ID.
Cuando la evaluación detecta un riesgo, el sistema debe crear una alerta con
el estudiante, el tipo de alerta y la fecha de generación.

## Decisión

Usamos `EstudianteRepository` para guardar y consultar estudiantes.
El método `guardar` almacena cada estudiante en un `ConcurrentHashMap` usando
su ID como clave. `buscarEstudiantePorId` devuelve un `Optional<Estudiante>`
que queda vacío cuando el ID no existe. Así, el controlador puede buscar
estudiantes sin conocer la estructura que los almacena.

Usamos `AlertaFactory` como fábrica simple. `GestorAlertas` evalúa las reglas
y decide si corresponde una alerta roja o amarilla. Luego llama a `crearRoja`
o `crearAmarilla`. La fábrica recibe el ID de la alerta y el estudiante,
asigna el tipo correspondiente y registra la fecha y hora de creación.

## Ejemplo

El controlador busca a Ana por su ID. Ana tiene promedio de 3.2 y registra
4 faltas en 20 clases. Como su inasistencia alcanza el 20 %, el gestor
da prioridad a la alerta roja y llama a `crearRoja`. La fábrica devuelve
una `Alerta` de tipo `ROJA` asociada a Ana.

## Consecuencias

- El repositorio permite probar el guardado y la búsqueda sin configurar una
  base de datos. Los registros se pierden al reiniciar la aplicación.
- La fábrica concentra la asignación del tipo y la fecha. Si cambia el umbral
  de inasistencia, el ajuste corresponde a la lógica de evaluación.
