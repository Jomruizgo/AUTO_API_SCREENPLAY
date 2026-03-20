# Quickstart: AUTO_API_SCREENPLAY

## Prerrequisitos

- Java 21 instalado (`java -version`)
- El `crud_service` de TicketRush corriendo en `http://localhost:8002`

## Ejecución

```bash
# Ejecutar pruebas y generar reporte Serenity
./gradlew clean test aggregate
```

## Reporte

Tras la ejecución, el reporte Serenity estará disponible en:

```
target/site/serenity/index.html
```

Abrir en un navegador para ver el resultado paso a paso del escenario
CRUD.

## Qué esperar

- 1 feature: `event_crud.feature`
- 1 escenario: ciclo CRUD completo (crear → consultar → actualizar →
  eliminar)
- 4 pasos con validaciones independientes
- Reporte detallado con cada llamada REST registrada
