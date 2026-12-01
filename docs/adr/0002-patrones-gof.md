# ADR-0002 — Uso de Repository y Factory en SATE-UNIAJC

**Estado:** Aceptada  
**Equipo:** System 4

## Contexto

Para evaluar a un estudiante, el controlador necesita encontrarlo por su ID.
Cuando la evaluación detecta un riesgo, el sistema debe crear una alerta con
el estudiante, el tipo de alerta y la fecha de generación.

## Opciones consideradas

1. Consultar el mapa directamente desde el controlador o acceder mediante una interfaz Repository.
2. Construir las alertas con un condicional centralizado o delegar la creación en fábricas especializadas.

## Decisión elegida

El controlador recibe la interfaz `EstudianteRepository`. La consola y el servidor inyectan `EstudianteRepositoryEnMemoria`, que encapsula el mapa por ID. En pruebas se puede suministrar un doble con el mismo contrato.

`AlertaFactory.evaluar` comprueba la condición y llama al Factory Method `crear`. Los creadores concretos `AlertaRojaFactory` y `AlertaAmarillaFactory` implementan ese método. El gestor recorre la lista en el orden recibido y toma la primera alerta. Para incorporar una regla se añade otro creador y se registra en la lista elegida al construir el gestor.

## Consecuencias

Los tests pueden sustituir la persistencia y extender la selección de alertas. Se añaden dos clases concretas y el orden de las reglas pasa a ser significativo. El almacenamiento en memoria se pierde al reiniciar el proceso.
