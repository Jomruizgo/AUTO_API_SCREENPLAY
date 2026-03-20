# Research: Ciclo CRUD de Eventos vía API REST

**Date**: 2026-03-20
**Feature**: 001-api-crud-events

## Decisiones técnicas

### 1. Serenity REST con Screenplay

- **Decision**: Usar `SerenityRest` como cliente HTTP dentro de Tasks
  que implementan `Performable`.
- **Rationale**: `serenity-rest-assured` 4.2.34 se integra nativamente
  con el reporting de Serenity. Cada llamada REST queda registrada
  automáticamente en el reporte paso a paso.
- **Alternatives**: RestAssured standalone (pierde integración con
  reporte), HttpClient (más verboso, sin beneficio).

### 2. Cucumber + JUnit Platform Suite como runner

- **Decision**: Usar `cucumber-junit-platform-engine` 7.22.2 con
  `@Suite` de JUnit Platform Suite 1.12.2.
- **Rationale**: Es el mecanismo estándar de Cucumber 7.x para
  integración con JUnit 5. Reemplaza el deprecated `@RunWith(Cucumber.class)`.
- **Alternatives**: JUnit 4 runner (deprecated), TestNG (incompatible
  con el stack definido).

### 3. Propagación de estado entre steps

- **Decision**: Usar `actor.remember()` / `actor.recall()` (API de
  Serenity Screenplay).
- **Rationale**: Es el mecanismo idiomático de Screenplay para
  compartir estado entre tasks. Evita variables estáticas y campos
  de instancia en step definitions, cumpliendo FR-005.
- **Alternatives**: `Serenity.setSessionVariable()` (funcional pero
  menos idiomático en Screenplay), campos estáticos (prohibido por
  constitución).

### 4. Modelo de datos (EventPayload)

- **Decision**: Crear un POJO `EventPayload` con `name` y `startsAt`.
- **Rationale**: El payload se usa en POST y PUT con valores distintos.
  Un POJO evita duplicar strings JSON y permite serialización
  automática vía REST Assured.
- **Alternatives**: Construir JSON inline con Maps (más verboso,
  propenso a typos), usar JSONObject (dependencia adicional
  innecesaria).

### 5. Questions: granularidad

- **Decision**: Dos questions: `ResponseCode` (status code) y
  `EventDetails` (campos del body).
- **Rationale**: `ResponseCode` se valida en los 4 pasos.
  `EventDetails` extrae `id` (POST) y `name` (GET, PUT). Cubren
  todas las validaciones del escenario sin crear una question por
  cada campo individual.
- **Alternatives**: Una question por campo (`EventId`, `EventName`,
  `StatusCode`) — más clases sin beneficio real para un solo
  escenario.

## NEEDS CLARIFICATION resueltos

Ninguno. Todos los aspectos técnicos están definidos por la
constitución y la especificación.
