<p align="center">
  <img src="assets/logo.png" width="160" alt="Logo del equipo System 4">
</p>

<h1 align="center">SATE-UNIAJC</h1>

<p align="center">
  <strong>Sistema de Alertas Tempranas y Acompañamiento Estudiantil</strong><br>
  System 4 · Ingeniería de Software I<br>
  Institución Universitaria Antonio José Camacho · Cali, Colombia
</p>

<p align="center">
  <a href="https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/ci.yml"><img src="https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/ci.yml/badge.svg?branch=main" alt="Estado de integración continua"></a>
  <a href="https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/cd.yml"><img src="https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/cd.yml/badge.svg?branch=main" alt="Estado de entrega continua"></a>
</p>

<p align="center">
  <a href="#probar-la-demo">Probar la demo</a> ·
  <a href="#reglas-de-alerta">Reglas de alerta</a> ·
  <a href="#arquitectura">Arquitectura</a> ·
  <a href="#documentación">Documentación</a>
</p>

## El proyecto

Una estudiante tiene un promedio de **3.2** y ha faltado a **4 de sus 20 clases**. ¿Qué alerta debería recibir? SATE evalúa ambos datos y genera una **alerta roja**: su inasistencia llegó al 20 % y superó el umbral del 15 %.

Ese es el problema que aborda **SATE-UNIAJC**. Cuando la asistencia y las notas se revisan manualmente en hojas de cálculo, una señal de riesgo puede llegar tarde a quien debe intervenir. El proyecto busca ayudar a los directores de programa a identificar a los estudiantes que necesitan acompañamiento y facilitar la coordinación con docentes y consejeros.

**Versión actual:** SATE se puede probar desde la consola o mediante una API HTTP local. La API recibe el ID de un estudiante, el total de clases y las inasistencias, y devuelve el resultado en JSON. Los estudiantes se almacenan en memoria durante la ejecución.

## Probar la demo

### Opción 1 · Ejecutar desde el código

Con **Java 17 y Maven** instalados, abre una terminal en la carpeta que contiene `pom.xml` y ejecuta:

```bash
mvn clean package
java -jar target/proyecto-ing-software-1.0-SNAPSHOT.jar
```

La demostración evalúa el caso de Ana y muestra:

```text
Ana - Resultado: ROJA
```

### Opción 2 · Descargar el JAR compilado

1. Abre [Entrega continua en GitHub Actions](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/cd.yml).
2. Entra en una ejecución exitosa y descarga **sate-uniajc** desde **Artifacts**.
3. Extrae el ZIP. Desde la carpeta que contiene el JAR, ejecuta:

   ```bash
   java -jar proyecto-ing-software-1.0-SNAPSHOT.jar
   ```
## Probar la API HTTP

Desde la carpeta que contiene `pom.xml`, compila el proyecto e inicia el servidor:

```bash
mvn clean package
java -cp target/proyecto-ing-software-1.0-SNAPSHOT.jar co.edu.uniajc.sate.controller.AlertaHttpServer
```

Deja el servidor abierto. En una segunda terminal de Codespaces, envía esta solicitud:

```bash
curl -i -X POST 'http://127.0.0.1:8080/api/evaluaciones?idEstudiante=1&totalClases=20&inasistencias=4'
```

El estudiante con ID `1` es Ana y su promedio es **3.2**. Cambia únicamente el valor de `inasistencias` para comprobar el límite:

| Solicitud | Respuesta esperada | Motivo |
|---|---|---|
| `inasistencias=4` | `200 OK` · `ROJA` | 4 de 20 clases equivalen al 20 %, por encima del límite. |
| `inasistencias=3` | `200 OK` · `alerta: null` | 3 de 20 equivalen exactamente al 15 % y su promedio es 3.2. |

El puerto se configura en `src/main/resources/application.properties`. Para detener el servidor, pulsa `Ctrl+C` en la primera terminal.

### Registrar datos y evaluar en vivo

En una segunda terminal, con un servidor recién iniciado:

```bash
API=http://127.0.0.1:8080/api
curl -sS -X POST "$API/notas?idEstudiante=1&actividad=parcial1&nota=2.9"
curl -sS -X POST "$API/asistencias?idEstudiante=1&fecha=2026-11-30&presente=false"
curl -sS -X POST "$API/asistencias?idEstudiante=1&fecha=2026-11-30&presente=true"
```

Resultados: **AMARILLA** por el promedio, **ROJA** por faltar a 1 de 1 clases y **AMARILLA** al corregir la asistencia. Cada registro devuelve la evaluación actual. La primera nota sustituye al promedio inicial de demostración; las actividades tienen igual peso. En esta demo hay una clase por estudiante y fecha. Repetir la misma actividad o fecha corrige el registro anterior. La memoria se reinicia al detener el servidor.

## Reglas de alerta

| Resultado | ¿Cuándo se genera? | Ejemplo |
|---|---|---|
| 🔴 **Roja** | La inasistencia supera el 15 %. Tiene prioridad. | 4 faltas en 20 clases. |
| 🟡 **Amarilla** | El promedio es inferior a 3.0 y la inasistencia es de hasta el 15 %. | Promedio de 2.9 y 3 faltas en 20 clases. |
| **Sin alerta** | El estudiante queda fuera de las dos condiciones anteriores. | Promedio de 4.2 y asistencia completa. |

**El límite importa.** Con promedio de 3.2, faltar a **3 de 20 clases** equivale exactamente al 15 % y deja a Ana sin alerta. Con **4 faltas**, la inasistencia sube al 20 % y la alerta roja tiene prioridad.

## Alcance del proyecto

| Módulo | Objetivo | Avance en esta versión |
|---|---|---|
| Registro académico | Registrar asistencia por clase y cargar notas parciales. | La API registra notas por actividad y asistencia por fecha, recalcula el promedio y evalúa el riesgo. |
| Motor de alertas | Detectar riesgo por promedio o inasistencia. | Implementado en Java y cubierto por pruebas unitarias. |
| Portal de acompañamiento | Solicitar tutorías y agendar citas con Bienestar Estudiantil. | Requisitos documentados en HU-08 y HU-09. |
| Panel analítico | Consultar indicadores por cohorte y exportar reportes. | Funcionalidad prevista para los directores de programa. |

<details>
<summary><strong>Ver las 10 historias de usuario</strong></summary>

| ID | Historia de usuario |
|---|---|
| HU-01 | Como usuario, quiero iniciar sesión con mi correo institucional y contraseña para acceder a las funciones de mi rol. |
| HU-02 | Como usuario, quiero recuperar mi contraseña mediante un token enviado a mi correo para restablecer mi acceso. |
| HU-03 | Como administrador, quiero gestionar los roles y permisos para controlar el acceso a las funciones del sistema. |
| HU-04 | Como docente, quiero registrar la asistencia diaria de mis clases para llevar el control de las inasistencias. |
| HU-05 | Como docente, quiero registrar las calificaciones parciales para actualizar el rendimiento académico de mis estudiantes. |
| HU-06 | Como director de programa, quiero visualizar alertas rojas cuando un estudiante supere el 15 % de inasistencias para intervenir a tiempo. |
| HU-07 | Como director de programa, quiero recibir una alerta amarilla cuando el promedio sea inferior a 3.0 y la inasistencia no supere el 15 %, para citar al estudiante a asesoría. |
| HU-08 | Como estudiante en riesgo, quiero solicitar una tutoría académica desde el portal móvil para recibir apoyo antes de los parciales. |
| HU-09 | Como tutor o psicólogo, quiero agendar y confirmar citas de acompañamiento para hacer seguimiento a los estudiantes asignados. |
| HU-10 | Como director, quiero exportar reportes de retención y deserción en PDF o Excel para presentarlos a la Decanatura. |

Los escenarios **Dado / Cuando / Entonces** están en [Casos de uso y criterios de aceptación](docs/casos_uso.md).

</details>

## Arquitectura

La aplicación arranca en `SateApplication`. El controlador busca al estudiante por su ID y pide al gestor que evalúe el riesgo. Si corresponde generar una alerta, la fábrica crea el objeto y el controlador lo convierte en una respuesta.

| Paquete | Responsabilidad |
|---|---|
| `model` | Representa al estudiante, el registro de asistencia y la alerta. |
| `repository` | Guarda estudiantes en memoria y permite buscarlos por ID. |
| `service` | Evalúa la inasistencia y el promedio para determinar el resultado. |
| `factory` | Crea alertas rojas o amarillas y registra la fecha de generación. |
| `controller` | Valida los datos de entrada y coordina la búsqueda y la evaluación. |
| `view` | Define el DTO que contiene los datos de la alerta de respuesta. |

## Pruebas y entrega continua

Para ejecutar las pruebas con JUnit 5:

```bash
mvn test
```

| Clase de prueba | Comportamiento que comprueba |
|---|---|
| `EvaluadorInasistenciaTest` | Distingue entre alcanzar el 15 % de inasistencia y superarlo. |
| `EstudianteRepositoryTest` | Recupera un estudiante guardado y devuelve un resultado vacío si el ID no existe. |
| `RegistroAcademicoTest` | Registrar y corregir notas y asistencias, recalcular el promedio y conservar los datos ante una entrada inválida. |
| `GestorAlertasTest` | Comprueba las alertas por promedio, la prioridad de la roja y el caso sin alerta. |

En GitHub Actions, **CI** ejecuta las pruebas. Al subir cambios a `main`, **CD** prueba el proyecto, genera el JAR, lo ejecuta y lo copia a un directorio de staging temporal. Allí inicia el servidor, comprueba por HTTP los tres resultados de la demo y publica el JAR.

## Evidencias de trabajo

- [Tablero inicial de GitHub Projects](docs/evidencias/tablero-inicial.png) e [historia HU-06](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/issues/13).
- [PR 20: pruebas rojas y corrección de reglas](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/pull/20), [PR 21: cero clases](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/pull/21) y [PR 23: interfaz Repository](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/pull/23).

## Documentación

| Si quieres conocer… | Consulta |
|---|---|
| La organización del equipo | [Acta de constitución](docs/acta_constitucion.md) |
| Los requisitos y el flujo de actividades | [Casos de uso y criterios de aceptación](docs/casos_uso.md) |
| Las entidades y sus relaciones | [Modelo de dominio](docs/modelo_dominio.md) · [Diagrama de clases](docs/diagrama_clases.md) |
| Las interacciones y el despliegue previstos | [Diagrama de secuencia](docs/secuencia.md) · [Diagrama de despliegue](docs/despliegue.md) |
| Las decisiones de arquitectura | [ADR-0001 · MVC](docs/adr/0001-patron-mvc.md) · [ADR-0002 · Repository y Factory](docs/adr/0002-patrones-gof.md) |

## Nuestra visión como equipo

> Queremos crear una herramienta sencilla y útil que ayude a que ningún estudiante de la UNIAJC se quede sin apoyo cuando lo necesite. Como grupo, nuestro objetivo es aprender a trabajar como un equipo real de desarrollo y entregar un sistema bien hecho del que nos sintamos orgullosos.
>
> — System 4
