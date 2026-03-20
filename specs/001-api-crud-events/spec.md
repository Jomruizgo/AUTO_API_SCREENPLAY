# Feature Specification: Ciclo CRUD de Eventos vía API REST

**Feature Branch**: `001-api-crud-events`
**Created**: 2026-03-20
**Status**: Draft
**Input**: Automatización del ciclo CRUD completo (POST → GET → PUT → DELETE) sobre el recurso `/api/events` del `crud_service` de TicketRush.

## User Scenarios & Testing *(mandatory)*

### HU-API-01 — Ciclo CRUD completo de un evento (Priority: P1)

Como consumidor de la API de TicketRush,
quiero crear, consultar, actualizar y eliminar un evento mediante
los endpoints REST, para validar el comportamiento completo de la
capa de servicios.

**Why this priority**: Es la única historia del repositorio y
constituye el MVP completo. Valida las cuatro operaciones fundamentales
del recurso eventos en un único flujo encadenado.

**Independent Test**: Ejecutar el escenario Cucumber contra
`http://localhost:8002`. El escenario es autónomo: crea su propio
dato, lo verifica, lo modifica, lo verifica de nuevo y lo elimina.

**Acceptance Scenarios**:

1. **Given** el servicio de eventos está disponible,
   **When** el consumidor registra un evento con nombre
   "Automated Test Event",
   **Then** el sistema confirma la creación y devuelve un
   identificador único no vacío.

2. **Given** un evento fue registrado exitosamente,
   **When** el consumidor consulta el evento por su identificador,
   **Then** el nombre del evento coincide con "Automated Test Event".

3. **Given** un evento existente con nombre "Automated Test Event",
   **When** el consumidor actualiza el nombre a
   "Updated Test Event",
   **Then** el sistema confirma la actualización y el nombre
   refleja el nuevo valor.

4. **Given** un evento existente que ya fue actualizado,
   **When** el consumidor elimina el evento por su identificador,
   **Then** el sistema confirma la eliminación exitosa.

---

### Edge Cases

- ¿Qué sucede si el servicio no está disponible al iniciar el
  escenario? El escenario falla con error de conexión; no se
  requiere retry automático.
- ¿Qué sucede si el POST no retorna un id? El flujo se detiene
  en el primer paso y el escenario falla explícitamente.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: La automatización MUST crear un evento enviando
  `name` y `startsAt` al endpoint de creación, y obtener un
  identificador (`id`) no vacío en la respuesta.
- **FR-002**: La automatización MUST consultar el evento recién
  creado usando el `id` obtenido y verificar que el campo `name`
  coincide con el valor enviado en la creación.
- **FR-003**: La automatización MUST actualizar el campo `name`
  del evento existente y verificar que la respuesta refleja el
  nuevo valor.
- **FR-004**: La automatización MUST eliminar el evento por su
  `id` y verificar que la operación finaliza con estado exitoso.
- **FR-005**: El `id` del evento MUST propagarse entre pasos del
  escenario mediante el mecanismo de sesión del framework, sin
  usar variables estáticas ni campos de instancia en las step
  definitions.
- **FR-006**: Cada paso MUST validar que el código de estado HTTP
  de la respuesta está en el rango 2xx antes de proceder.

### Key Entities

- **Event**: recurso principal del sistema bajo prueba. Atributos
  relevantes: `id` (identificador único asignado por el servidor),
  `name` (nombre del evento), `startsAt` (fecha/hora de inicio).

### Assumptions

- El `crud_service` está corriendo en `http://localhost:8002` antes
  de ejecutar la automatización.
- El endpoint base del recurso es `/api/events`.
- El payload de creación y actualización usa JSON con los campos
  `name` y `startsAt`.
- No se requiere autenticación para acceder a los endpoints.
- El `id` se retorna en el body de la respuesta del POST.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: El escenario CRUD completo se ejecuta de principio a
  fin sin errores cuando el servicio está disponible.
- **SC-002**: El reporte de resultados se genera correctamente y
  muestra el resultado del escenario con detalle paso a paso.
- **SC-003**: Cada paso del escenario valida su condición de
  aceptación de forma independiente (creación retorna id, consulta
  coincide nombre, actualización refleja cambio, eliminación
  confirma éxito).
- **SC-004**: El proyecto se ejecuta con un único comando sin
  configuración manual adicional más allá de tener el servicio
  corriendo.
