# Tasks: Ciclo CRUD de Eventos vía API REST

**Input**: Design documents from `/specs/001-api-crud-events/`
**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/

**Tests**: No se solicitan pruebas adicionales sobre la automatización (constitución VII).

**Organization**: Una única historia de usuario (HU-API-01). Las tareas están organizadas en setup, fundacional, implementación del escenario y polish.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[US1]**: Maps to HU-API-01 (única historia)
- Include exact file paths in descriptions

## Phase 1: Setup

**Purpose**: Inicializar proyecto Gradle con dependencias y configuración

- [x] T001 Create `build.gradle` with Java 21 toolchain, serenity-gradle-plugin 4.2.34, and all dependencies per constitution (serenity-core 4.2.34, serenity-cucumber 4.2.34, serenity-rest-assured 4.2.34, cucumber-junit-platform-engine 7.22.2, junit-platform-suite 1.12.2, junit-jupiter 5.12.2, assertj-core 3.27.3)
- [x] T002 [P] Create `gradle/wrapper/` with Gradle wrapper files (`gradlew`, `gradlew.bat`, `gradle-wrapper.jar`, `gradle-wrapper.properties`)
- [x] T003 [P] Create `src/test/resources/serenity.conf` with `serenity.project.name` and `restapi.base.url = "http://localhost:8002"` (no webdriver config)
- [x] T004 [P] Create `settings.gradle` with project name `AUTO_API_SCREENPLAY`

**Checkpoint**: `./gradlew tasks` debe ejecutar sin errores.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Componentes compartidos que bloquean la implementación del escenario

- [x] T005 Create `EventPayload.java` POJO in `src/test/java/com/ticketrush/automation/models/EventPayload.java` with fields `name` (String) and `startsAt` (String), parameterized constructor `(name, startsAt)`, and getters (no setters — create distinct instances for POST and PUT)
- [x] T006 [P] Create `event_crud.feature` in `src/test/resources/features/event_crud.feature` with declarative Gherkin scenario for full CRUD cycle (4 steps: register, query, update, delete) — no HTTP verbs or status codes in step text
- [x] T007 [P] Create `CrudTestRunner.java` in `src/test/java/com/ticketrush/automation/runners/CrudTestRunner.java` with `@Suite`, `@IncludeEngines("cucumber")`, `@SelectClasspathResource("features")`, and `@ConfigurationParameter` for glue path `com.ticketrush.automation.stepdefinitions`

**Checkpoint**: La estructura de paquetes existe y el feature file es parseable.

---

## Phase 3: User Story 1 — Ciclo CRUD completo (Priority: P1)

**Goal**: Implementar el escenario CRUD end-to-end con patrón Screenplay

**Independent Test**: `./gradlew clean test aggregate` con `crud_service` corriendo en localhost:8002

### Tasks (Screenplay components)

- [x] T008 [P] [US1] Create `CreateEvent.java` Task in `src/test/java/com/ticketrush/automation/tasks/CreateEvent.java` — implements `Performable`, sends POST to `/api/events` with `EventPayload` body
- [x] T009 [P] [US1] Create `GetEvent.java` Task in `src/test/java/com/ticketrush/automation/tasks/GetEvent.java` — implements `Performable`, sends GET to `/api/events/{id}` using recalled `eventId`
- [x] T010 [P] [US1] Create `UpdateEvent.java` Task in `src/test/java/com/ticketrush/automation/tasks/UpdateEvent.java` — implements `Performable`, sends PUT to `/api/events/{id}` with modified `EventPayload`
- [x] T011 [P] [US1] Create `DeleteEvent.java` Task in `src/test/java/com/ticketrush/automation/tasks/DeleteEvent.java` — implements `Performable`, sends DELETE to `/api/events/{id}`
- [x] T012 [P] [US1] Create `ResponseCode.java` Question in `src/test/java/com/ticketrush/automation/questions/ResponseCode.java` — implements `Question<Integer>`, extracts status code from last response
- [x] T013 [P] [US1] Create `EventDetails.java` Question in `src/test/java/com/ticketrush/automation/questions/EventDetails.java` — implements `Question<String>`, extracts a named field (`id`, `name`) from response body
- [x] T014 [US1] Create `EventCrudStepDefinitions.java` in `src/test/java/com/ticketrush/automation/stepdefinitions/EventCrudStepDefinitions.java` — orchestrates Actor with Tasks and Questions, uses `actor.remember()`/`actor.recall()` for eventId propagation, validates with AssertJ assertions (depends on T005–T013)

**Checkpoint**: `./gradlew clean test aggregate` pasa verde con reporte Serenity generado.

---

## Phase 4: Polish & Cross-Cutting

**Purpose**: Documentación y validación final

- [x] T015 Create `README.md` at repository root with: project description, prerequisites (Java 21, crud_service running), execution command (`./gradlew clean test aggregate`), and report location (`target/site/serenity/`)
- [x] T016 Validate quickstart by running `./gradlew clean test aggregate` end-to-end and confirming Serenity report is generated at `target/site/serenity/index.html`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — start immediately
- **Foundational (Phase 2)**: Depends on T001 (build.gradle must exist). T005, T006, T007 can run in parallel once T001 is complete
- **US1 (Phase 3)**: Depends on Phase 2 completion. T008–T013 can all run in parallel. T014 depends on all prior tasks (T005–T013)
- **Polish (Phase 4)**: Depends on Phase 3 completion

### Parallel Opportunities

```text
Phase 1: T001 → then T002, T003, T004 in parallel
Phase 2: T005, T006, T007 in parallel (after T001)
Phase 3: T008, T009, T010, T011, T012, T013 in parallel → then T014
Phase 4: T015, T016 sequential (T016 validates the whole project)
```

### Implementation Strategy

1. Complete Phase 1 + Phase 2 → project compiles
2. Complete Phase 3 → escenario ejecutable
3. Complete Phase 4 → entregable final
