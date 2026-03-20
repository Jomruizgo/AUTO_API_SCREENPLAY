# Data Model: Ciclo CRUD de Eventos

**Date**: 2026-03-20
**Feature**: 001-api-crud-events

## Entidades

### Event (recurso del SUT)

El recurso gestionado por el `crud_service`. No es una entidad propia
del proyecto de automatización, sino el objeto que el API expone.

| Campo | Tipo | Origen | Uso en escenario |
|-------|------|--------|------------------|
| `id` | String/Number | Asignado por servidor en POST | Encadenar GET, PUT, DELETE |
| `name` | String | Enviado por cliente | Validar en GET y PUT |
| `startsAt` | String (ISO 8601) | Enviado por cliente | Parte del payload, sin validación explícita |

### EventPayload (POJO del proyecto)

Clase Java que encapsula el body JSON para POST y PUT.

| Campo | Tipo Java | Serialización JSON |
|-------|-----------|-------------------|
| `name` | `String` | `"name"` |
| `startsAt` | `String` | `"startsAt"` |

**Notas**:
- `id` no forma parte del payload porque lo asigna el servidor.
- `startsAt` se mantiene como `String` para simplificar; no se
  necesita parsing de fechas en la automatización.

## Estado compartido (Serenity Session)

| Key | Tipo | Producido por | Consumido por |
|-----|------|---------------|---------------|
| `"eventId"` | String | Step de creación (extraído del POST) | Steps de consulta, actualización y eliminación |
