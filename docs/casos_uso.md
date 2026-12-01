# Casos de uso de SATE-UNIAJC

## Diagramas

### Casos de uso
```mermaid
flowchart LR
    docente["Docente"] --> nota(["Registrar nota"])
    docente --> asistencia(["Registrar asistencia"])
    nota --> evaluar(["Evaluar riesgo"])
    asistencia --> evaluar
    director["Director"] --> evaluar
```

![Diagrama de casos de uso de SATE-UNIAJC](Caso.Sate-uniajc.png)

### Actividades
```mermaid
flowchart TD
    registrar["Guardar nota o asistencia"] --> evaluar{"¿Faltas superiores al 15 %?"}
    evaluar -->|Sí| roja["Alerta roja"]
    evaluar -->|No| promedio{"¿Promedio inferior a 3.0?"}
    promedio -->|Sí| amarilla["Alerta amarilla"]
    promedio -->|No| ninguna["Sin alerta"]
```

![Diagrama de actividades de SATE-UNIAJC](Diagrama%20de%20actividades.drawio.png)

## Criterios de aceptación

Estos escenarios describen el comportamiento esperado del sistema. Las
pruebas de `GestorAlertasTest` cubren la decisión del motor de alertas.

| Historia | Dado | Cuando | Entonces |
|---|---|---|---|
| HU-01 · Iniciar sesión | Un docente tiene una cuenta institucional activa. | Ingresa su correo y contraseña correctos. | Accede a las funciones de su rol. |
| HU-02 · Recuperar contraseña | Un usuario solicitó recuperar el acceso y recibió un token válido. | Usa el token para registrar una nueva contraseña. | Puede iniciar sesión con la nueva contraseña. |
| HU-03 · Gestionar roles | Un administrador está consultando una cuenta de usuario. | Le asigna el rol de docente. | El usuario obtiene los permisos correspondientes a ese rol. |
| HU-04 · Registrar asistencia | Un docente tiene una clase programada y un estudiante inscrito. | Marca al estudiante como ausente y guarda el registro. | La ausencia queda asociada al estudiante y a esa clase. |
| HU-05 · Registrar calificaciones | Un estudiante está inscrito en una asignatura. | El docente guarda una nota parcial. | La nota queda registrada y se actualiza el promedio con igual peso por actividad. |
| HU-06 · Alerta por inasistencia | Una estudiante tiene promedio de 3.2 y faltó a 4 de 20 clases. | Se evalúa su riesgo. | Se genera una alerta roja porque el 20 % de inasistencia supera el límite del 15 %. |
| HU-07 · Alerta por rendimiento | Una estudiante tiene promedio de 2.9 y faltó a 3 de 20 clases. | Se evalúa su riesgo. | Se genera una alerta amarilla por el promedio. La inasistencia es exactamente del 15 %. |
| HU-08 · Solicitar tutoría | Un estudiante en riesgo tiene acceso al portal. | Envía una solicitud de tutoría académica. | La solicitud queda registrada para su atención. |
| HU-09 · Confirmar una cita | Un tutor tiene una solicitud de acompañamiento pendiente. | Asigna fecha y hora y confirma la cita. | El estudiante puede consultar la cita confirmada. |
| HU-10 · Exportar reportes | Un director consulta las estadísticas de una cohorte. | Selecciona la exportación a PDF o Excel. | Obtiene un archivo en el formato elegido con los datos de la cohorte. |

## Reglas del motor de alertas

- Se genera alerta roja si la inasistencia supera el 15 %.
- Se genera alerta amarilla si el promedio es inferior a 3.0 y no se cumple una condición de alerta roja.
- Si ninguna regla se cumple, la evaluación termina sin generar una alerta.
