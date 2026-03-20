# Contrato API: /api/events

**Base URL**: `http://localhost:8002`
**Recurso**: `/api/events`

## Endpoints consumidos por la automatización

### POST /api/events

Crea un evento.

**Request**:
```json
{
  "name": "Automated Test Event",
  "startsAt": "2099-12-31T20:00:00Z"
}
```

**Response esperada**: Status 2xx
```json
{
  "id": "<string|number>",
  "name": "Automated Test Event",
  "startsAt": "2099-12-31T20:00:00Z"
}
```

**Campos relevantes**: `id` (extraer para encadenar operaciones).

---

### GET /api/events/{id}

Consulta un evento por su identificador.

**Response esperada**: Status 2xx
```json
{
  "id": "<mismo id>",
  "name": "Automated Test Event",
  "startsAt": "2099-12-31T20:00:00Z"
}
```

**Validación**: `name` MUST coincidir con el valor enviado en POST.

---

### PUT /api/events/{id}

Actualiza un evento existente.

**Request**:
```json
{
  "name": "Updated Test Event",
  "startsAt": "2099-12-31T20:00:00Z"
}
```

**Response esperada**: Status 2xx
```json
{
  "id": "<mismo id>",
  "name": "Updated Test Event",
  "startsAt": "2099-12-31T20:00:00Z"
}
```

**Validación**: `name` MUST reflejar el nuevo valor.

---

### DELETE /api/events/{id}

Elimina un evento por su identificador.

**Response esperada**: Status 2xx o 204.
**Body**: puede estar vacío.
