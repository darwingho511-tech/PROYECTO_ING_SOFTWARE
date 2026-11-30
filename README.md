# Nombre del equipo System 4

[![Integración continua](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/ci.yml)
[![Entrega continua](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/cd.yml/badge.svg?branch=main)](https://github.com/darwingho511-tech/PROYECTO_ING_SOFTWARE/actions/workflows/cd.yml)


Logo de equipo:

<img width="350" height="350" alt="logo github" src="https://github.com/user-attachments/assets/11d4ceae-76e1-4f75-a016-0a6f5e7ef6e0" />

SATE-UNIAJC
Para consolidar los aprendizajes prácticos de Ingeniería de Software I de manera profesional, durante el semestre todos los equipos Scrum constituidos desarrollarán el proyecto: SATE-UNIAJC: Sistema de Alertas Tempranas y Acompañamiento Estudiantil. Este sistema responde a una necesidad crítica de retención estudiantil en la institución, sustituyendo el monitoreo manual de bajo impacto de la Decanatura.

Fórmula de Negocio (Product Vision Statement):

Para los Directores de Programa de Ingeniería de la UNIAJC, el sistema SATE-UNIAJC es una plataforma de software web de gestión académica que automatiza la detección temprana de estudiantes en riesgo de deserción y el agendamiento de tutorías. A diferencia del reporte manual tardío actual en plantillas de Excel, nuestro producto provee alertas tempranas en tiempo real y un flujo de comunicación bidireccional ágil entre estudiantes, docentes y consejeros académicos.

Módulos del Sistema Requeridos (Alcance Global): 1. Módulo de Registro Académico: Interfaz y API para que docentes registren asistencia clase a clase y carguen

notas parciales.

2. Motor de Reglas de Alerta: Algoritmo configurable que dispara alertas automáticas por colores: Alerta Roja (inasistencia > 15% o promedio < 3.0); Alerta Amarilla (promedio entre 3.0 y 3.4).

3. Portal de Acompañamiento: Agendamiento automatizado de tutorías académicas con docentes y citas psicopedagógicas con Bienestar Estudiantil.

4. Dashboard Analítico: Visualizaciones gráficas para Directores de Programa para inspeccionar la tasa de deserción proyectada por cohorte y la efectividad de las tutorías.

Nuestra visión como equipo (Siystem 4):
Queremos crear una herramienta sencilla y útil que ayude a que ningún estudiante de la UNIAJC se quede sin apoyo cuando lo necesite. Como grupo, nuestro objetivo es aprender a trabajar como un equipo real de desarrollo y entregar un sistema bien hecho del que nos sintamos orgullosos.

Historias de Usuario

HU-01
Como usuario del sistema, quiero iniciar sesión con mi correo institucional y contraseña, para acceder a mis funciones según mi rol (Docente, Estudiante, Director)

HU-02
Como usuario, quiero recuperar mi contraseña mediante un token enviado a mi correo, para restablecer mi acceso en caso de olvido.

HU-03
Como administrador, quiero gestionar los roles y permisos de los usuarios, para garantizar la seguridad del sistema.

HU-04
Como docente, quiero registrar la asistencia diaria de mis clases, para llevar el control en tiempo real de las inasistencias.

HU-05
Como docente, quiero registrar las calificaciones parciales de las asignaturas, para actualizar el rendimiento académico.

HU-06
Como director de programa, quiero visualizar alertas rojas cuando un estudiante supere el 15% de inasistencias, para intervenir preventivamente.

HU-07 
Como director de programa, quiero recibir una alerta amarilla cuando un estudiante tenga un promedio entre 3.0 y 3.4, inclusive, y su inasistencia no supere el 15 %, para citarlo a asesoría académica.

HU-08 
Como estudiante en riesgo, quiero solicitar una tutoría académica desde el portal móvil, para recibir apoyo antes de los parciales.

HU-09
Como tutor/psicólogo, quiero agendar y confirmar citas de acompañamiento, para hacer seguimiento a los estudiantes asignados. 

HU-10
Como director, quiero exportar reportes estadísticos de retención y deserción en PDF/Excel, para presentar a la Decanatura. 

<img width="382" height="382" alt="Caso Sate-uniajc" src="https://github.com/user-attachments/assets/ca874b05-2c97-428c-8181-1b86f39a5133" />
<img width="758" height="577" alt="Diagrama de actividades drawio" src="https://github.com/user-attachments/assets/748088bc-9888-43cc-ac3f-f37d63fcdf10" />

## Cómo probar y ejecutar SATE-UNIAJC

Desde la carpeta que contiene `pom.xml`, usa Java 17 y Maven para ejecutar
las pruebas y generar el JAR:

```bash
mvn clean package
```

Ejecuta la demostración por consola:

```bash
java -jar target/proyecto-ing-software-1.0-SNAPSHOT.jar
```

La salida esperada es `Ana - Resultado: ROJA`. Ana faltó a 4 de 20 clases:
su 20 % de inasistencia supera el umbral del 15 %.

Los escenarios de aceptación y los diagramas se encuentran en
[Casos de uso](docs/casos_uso.md).

