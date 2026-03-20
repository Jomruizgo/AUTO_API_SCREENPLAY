# Implementation Plan: Ciclo CRUD de Eventos vía API REST

**Branch**: `001-api-crud-events` | **Date**: 2026-03-20 | **Spec**: [spec.md](spec.md)
**Input**: Feature specification from `/specs/001-api-crud-events/spec.md`

## Summary

Implementar un proyecto Gradle con Serenity BDD + Cucumber que ejecute
un único escenario Screenplay de ciclo CRUD completo (POST → GET →
PUT → DELETE) contra el endpoint `/api/events` del `crud_service` de
TicketRush en `http://localhost:8002`.

## Technical Context

**Language/Version**: Java 21
**Primary Dependencies**: Serenity BDD 4.2.34, Serenity REST Assured 4.2.34, Cucumber 7.22.2
**Storage**: N/A (el SUT maneja su propia persistencia)
**Testing**: Cucumber + JUnit Platform Suite 1.12.2, JUnit Jupiter 5.12.2, AssertJ 3.27.3
**Target Platform**: JVM (ejecución local contra servicio en localhost)
**Project Type**: Test automation project (Screenplay API)
**Performance Goals**: N/A (automatización, no sistema productivo)
**Constraints**: Versiones fijadas por constitución; 1 escenario único
**Scale/Scope**: 1 feature file, 1 escenario, 4 tasks, 2-3 questions

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Principio | Estado | Evidencia |
|-----------|--------|-----------|
| I. Screenplay Pattern | ✅ PASS | Tasks (Performable) + Questions (Question<T>) + Actor |
| II. Bounded Scope | ✅ PASS | 1 escenario CRUD, sin POM, sin escenarios de error |
| III. Declarative Gherkin | ✅ PASS | Steps describen intención de negocio, sin verbos HTTP |
| IV. Separation of Concerns | ✅ PASS | StepDefs orquestan, Tasks construyen requests, Questions extraen datos |
| V. Code Clarity | ✅ PASS | Código en inglés, nombres semánticos, sin comentarios |
| VI. Pinned Dependencies | ✅ PASS | Versiones exactas según constitución |
| VII. No Overengineering | ✅ PASS | Arquitectura mínima, models/ solo si evita duplicación |

## Project Structure

### Documentation (this feature)

```text
specs/001-api-crud-events/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── api-events.md
└── tasks.md
```

### Source Code (repository root)

```text
build.gradle
serenity.conf
src/test/
├── java/com/ticketrush/automation/
│   ├── models/
│   │   └── EventPayload.java
│   ├── tasks/
│   │   ├── CreateEvent.java
│   │   ├── GetEvent.java
│   │   ├── UpdateEvent.java
│   │   └── DeleteEvent.java
│   ├── questions/
│   │   ├── ResponseCode.java
│   │   └── EventDetails.java
│   ├── stepdefinitions/
│   │   └── EventCrudStepDefinitions.java
│   └── runners/
│       └── CrudTestRunner.java
└── resources/
    ├── features/
    │   └── event_crud.feature
    └── serenity.conf
```

**Structure Decision**: Proyecto Gradle single-module. Todo el código
vive en `src/test/` porque es un proyecto exclusivamente de
automatización. Los paquetes siguen el encarpetado obligatorio del
patrón Screenplay: `tasks/`, `questions/`, `stepdefinitions/`,
`runners/`, `models/`.

### Decisiones de diseño

**models/ — justificación**: Se incluye `EventPayload.java` como POJO
para encapsular el payload JSON del evento (`name`, `startsAt`). Evita
construir strings JSON manualmente en cada Task y permite reusar el
mismo objeto en POST y PUT con valores distintos. No es una capa
genérica; es una clase concreta para un recurso concreto.

**Tasks (1 por verbo HTTP)**:
- `CreateEvent`: POST a `/api/events` con EventPayload
- `GetEvent`: GET a `/api/events/{id}`
- `UpdateEvent`: PUT a `/api/events/{id}` con EventPayload modificado
- `DeleteEvent`: DELETE a `/api/events/{id}`

**Questions (las mínimas necesarias)**:
- `ResponseCode`: extrae el status code de la última respuesta
- `EventDetails`: extrae campos específicos (`id`, `name`) del body

**Propagación de estado**: El `id` retornado por POST se almacena
con `actor.remember("eventId", id)` y se recupera con
`actor.recall("eventId")` en los steps subsiguientes.

**Runner**: `CrudTestRunner.java` usa `@Suite` de JUnit Platform +
`@IncludeEngines("cucumber")` + `@SelectClasspathResource("features")`
+ `@ConfigurationParameter` para glue path. El plugin de Serenity
para Cucumber es `io.cucumber.core.plugin.SerenityReporterParallel`
(no `SerenityReporterParallelPlugin`).

**serenity.conf**: Solo `serenity.project.name` y
`restapi.base.url = "http://localhost:8002"`. Sin webdriver.

**build.gradle**: Plugin `net.serenity-bdd.serenity-gradle-plugin`
4.2.34, dependencias fijadas por constitución (incluyendo
`serenity-screenplay-rest` 4.2.34 para interacciones REST de
Screenplay), Java toolchain 21, task `test` finalizada por
`aggregate` para generar reporte.

## Complexity Tracking

> Sin violaciones a la constitución. No aplica.
