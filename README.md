# AUTO_API_SCREENPLAY — TicketRush

Automatización API con Serenity BDD + Cucumber usando el patrón
Screenplay para validar el ciclo CRUD completo del recurso eventos
en el `crud_service` de TicketRush.

## Prerrequisitos

- Java 21
- El `crud_service` de TicketRush corriendo en `http://localhost:8002`

## Ejecución

```bash
./gradlew clean test aggregate
```

## Reporte

Tras la ejecución, el reporte Serenity estará disponible en:

```
target/site/serenity/index.html
```

## Escenario

Un único escenario que recorre el ciclo CRUD completo:

1. Crea un evento con nombre específico
2. Consulta el evento y verifica que el nombre coincide
3. Actualiza el nombre del evento y verifica el cambio
4. Elimina el evento y confirma la eliminación

## Estructura

```
src/test/java/com/ticketrush/automation/
├── models/            EventPayload (POJO del body JSON)
├── tasks/             CreateEvent, GetEvent, UpdateEvent, DeleteEvent
├── questions/         ResponseCode, EventDetails
├── stepdefinitions/   EventCrudStepDefinitions
└── runners/           CrudTestRunner

src/test/resources/
├── features/          event_crud.feature
└── serenity.conf
```
