<!--
=== Sync Impact Report ===
Version change: 1.0.0 → 1.1.0
Added principles:
  - I. Screenplay Pattern
  - II. Bounded Scope
  - III. Declarative Gherkin
  - IV. Separation of Concerns
  - V. Code Clarity
  - VI. Pinned Dependencies
  - VII. No Overengineering
Added sections:
  - Technology Stack
  - Expected Deliverables
Removed sections: none
Templates requiring updates:
  - .specify/templates/plan-template.md ⚠ pending (adapt on /speckit.plan)
  - .specify/templates/spec-template.md ⚠ pending (adapt on /speckit.specify)
  - .specify/templates/tasks-template.md ⚠ pending (adapt on /speckit.tasks)
Follow-up TODOs: none
===========================
-->

# AUTO_API_SCREENPLAY Constitution

## Core Principles

### I. Screenplay Pattern

Toda la automatización MUST seguir el patrón Screenplay de Serenity BDD:

- Cada **Task** MUST implementar `Performable` y encapsular exactamente
  una operación HTTP (POST, GET, PUT o DELETE).
- Cada **Question** MUST implementar `Question<T>` y extraer exactamente
  un dato de la respuesta HTTP.
- El **Actor** interactúa con el sistema exclusivamente a través de
  Tasks y Questions; ningún otro componente ejecuta llamadas HTTP.

### II. Bounded Scope

Este repositorio cubre exactamente **un escenario** de automatización:

- El escenario MUST recorrer un ciclo CRUD completo:
  POST → GET → PUT → DELETE.
- No se MUST agregar escenarios adicionales ni escenarios de error
  separados.
- No se MUST incluir Page Object Model ni Page Factory; este
  repositorio es exclusivamente de API.

### III. Declarative Gherkin

Los archivos `.feature` MUST estar escritos en Gherkin declarativo
enfocado en comportamiento de negocio:

- Los steps NO MUST contener verbos HTTP (POST, GET, PUT, DELETE).
- Los steps NO MUST exponer códigos de estado HTTP (200, 201, 404).
- El lenguaje MUST describir intención de negocio, no detalles técnicos
  de implementación.

### IV. Separation of Concerns

La responsabilidad de cada capa MUST estar estrictamente delimitada:

- **Step Definitions**: orquestación pura. NO MUST contener lógica de
  construcción de requests ni validaciones directas de respuesta.
- **Tasks** (`tasks/`): construcción y ejecución de requests HTTP.
- **Questions** (`questions/`): extracción y retorno de datos de
  respuesta.
- El ID del evento creado MUST propagarse entre steps usando el contexto
  de Serenity (`setSessionVariable` / `sessionVariableCalled`), nunca
  mediante variables estáticas ni campos de instancia en los steps.

### V. Code Clarity

- Todo el código MUST estar en inglés.
- La documentación puede estar en español.
- Nombres de clases, métodos y variables MUST ser semánticos y
  autoexplicativos.
- NO MUST existir código comentado dentro de clases.
- El código MUST ser lo bastante claro como para no requerir
  comentarios explicativos.

### VI. Pinned Dependencies

Las versiones del stack están probadas en el repositorio hermano
`AUTO_FRONT_POM_FACTORY` y NO MUST modificarse salvo incompatibilidad
demostrada:

| Dependencia | Versión |
|---|---|
| Java | 21 |
| Gradle plugin `net.serenity-bdd.serenity-gradle-plugin` | 4.2.34 |
| Serenity BDD | 4.2.34 |
| Serenity REST Assured | 4.2.34 |
| Serenity Screenplay REST | 4.2.34 |
| Cucumber | 7.22.2 |
| `cucumber-junit-platform-engine` | 7.22.2 |
| JUnit Platform Suite | 1.12.2 |
| JUnit Jupiter | 5.12.2 |
| AssertJ | 3.27.3 |

### VII. No Overengineering

- La arquitectura MUST ser la mínima suficiente para implementar el
  escenario CRUD requerido.
- NO MUST crearse capas adicionales de pruebas para validar la propia
  automatización, salvo que exista lógica auxiliar no trivial que
  realmente lo justifique.
- NO MUST agregarse abstracciones, utilidades o helpers para
  operaciones que se usan una sola vez.

## Technology Stack

| Componente | Tecnología |
|---|---|
| Lenguaje | Java 21 |
| Build tool | Gradle con `net.serenity-bdd.serenity-gradle-plugin` 4.2.34 |
| Framework | Serenity BDD 4.2.34 |
| Runner | Cucumber 7.22.2 + `cucumber-junit-platform-engine` |
| Cliente REST | Serenity REST (`serenity-rest-assured` 4.2.34) |
| Screenplay REST | `serenity-screenplay-rest` 4.2.34 (interacciones Post, Get, Put, Delete, CallAnApi) |
| Patrón | Screenplay (Tasks + Questions + Actor) |
| Aserciones | AssertJ 3.27.3 |
| Test engine | JUnit Platform Suite 1.12.2, JUnit Jupiter 5.12.2 |

## Expected Deliverables

- Proyecto ejecutable con `gradle clean test aggregate`.
- Reporte Serenity generado en `target/site/serenity/`.
- README.md con pasos de ejecución.

## Implementation Notes

Lecciones verificadas durante la implementación de `001-api-crud-events`
que MUST tenerse en cuenta en futuras specs:

1. **`serenity-screenplay-rest` es dependencia obligatoria**: El módulo
   `serenity-rest-assured` provee el cliente REST bajo nivel, pero las
   interacciones Screenplay (Post, Get, Put, Delete) y la habilidad
   `CallAnApi` viven en `serenity-screenplay-rest`. Sin esta
   dependencia, las Tasks no compilan.

2. **Plugin Cucumber para Serenity**: La clase correcta del plugin es
   `io.cucumber.core.plugin.SerenityReporterParallel` (no
   `SerenityReporterParallelPlugin`). Verificado en
   `serenity-cucumber-4.2.34.jar`.

3. **Setup del Actor con OnStage**: Para que el actor retenga
   habilidades (como `CallAnApi`) al usar `OnStage`, MUST registrarse
   así: `OnStage.theActorCalled("Name").whoCan(CallAnApi.at(url))`.
   Crear un actor con `Actor.named()` por separado y luego llamar
   `OnStage.theActorCalled()` produce un actor distinto sin las
   habilidades asignadas.

## Governance

- Esta constitución es el documento rector del repositorio. Cualquier
  decisión de diseño o implementación MUST ser consistente con los
  principios aquí definidos.
- Enmiendas requieren: justificación documentada, actualización de
  versión semántica y revisión de impacto en templates dependientes.
- Política de versionado:
  - MAJOR: eliminación o redefinición incompatible de principios.
  - MINOR: adición de principios o expansión material de guías.
  - PATCH: correcciones de redacción, typos, refinamientos no
    semánticos.
- Revisión de cumplimiento: todo código entregado MUST verificarse
  contra los principios antes de considerarse completo.

**Version**: 1.1.0 | **Ratified**: 2026-03-20 | **Last Amended**: 2026-03-20
