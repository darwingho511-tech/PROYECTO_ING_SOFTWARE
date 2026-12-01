# ADR-0001 — Adopción del patrón MVC en SATE-UNIAJC

**Estado:** Aceptada  
**Equipo:** System 4

## Contexto

SATE evalúa la asistencia y el promedio de los estudiantes para generar alertas
académicas. El sistema debe poder aplicar las mismas reglas desde la demostración
por consola y desde la API REST local.

## Opciones consideradas

Concentrar la validación, el cálculo y la salida en el handler HTTP, o separar modelo, vista y controlador para reutilizar la evaluación desde la consola.

## Decisión elegida

Adoptamos el patrón Modelo-Vista-Controlador (MVC) para distribuir las
responsabilidades de la aplicación.

| Componente | Responsabilidad en SATE |
|---|---|
| Modelo | `Estudiante`, `RegistroAsistencia` y `Alerta` representan los datos del dominio. `GestorAlertas` y `EvaluadorInasistencia` aplican las reglas académicas. |
| Vista | `AlertaResponse` reúne los campos que se entregan al consultar una alerta. En la demostración actual, `SateApplication` muestra el resultado en consola. |
| Controlador | `EstudianteController` valida los datos de asistencia, busca al estudiante por ID y solicita la evaluación al gestor. |

## Ejemplo de funcionamiento

Ana tiene un promedio de 3.2 y registra 4 faltas en 20 clases. El controlador
recibe esos datos y busca a Ana en el repositorio. El gestor calcula una
inasistencia del 20 % y solicita a `AlertaFactory` una alerta roja porque
se superó el límite del 15 %. El controlador convierte la alerta en
`AlertaResponse` y la aplicación muestra `Ana - Resultado: ROJA`.

## Consecuencias

Podemos probar las reglas académicas con JUnit sin iniciar una interfaz ni un
servidor web. La ruta HTTP y la consola reutilizan el controlador. Como contrapartida, agregar un campo a la respuesta exige revisar
la conversión entre `Alerta` y `AlertaResponse`.
