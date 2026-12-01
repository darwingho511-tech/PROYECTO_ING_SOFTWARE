# Despliegue de la demostración

```mermaid
flowchart TD
    fuente["GitHub · repositorio"] --> runner["Runner de GitHub Actions"]
    runner --> staging["Staging efímero · servidor Java con el JAR"]
    cliente["Cliente HTTP de prueba"] --> staging
    staging --> ram["Repositorio en memoria"]
    runner --> zip["Artefacto descargable"]
    ram -. "Evolución prevista" .-> db[("Base de datos persistente")]
```

El ensayo de staging vive en el runner durante el job de CD. La base de datos corresponde al diseño futuro.
