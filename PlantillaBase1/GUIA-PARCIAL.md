# Guia Rapida Para Parcial Practico

Esta guia explica como usar la plantilla bajo presion en un examen de Programacion N-Capas.

## 1. Archivos A Crear Primero

Orden recomendado:

1. `domain/entities`: crea la entidad con `@Entity`, `@Id` y campos.
2. `domain/dto/request`: crea DTOs de entrada con validaciones.
3. `domain/dto/response`: crea DTO de salida.
4. `repositories`: extiende `JpaRepository`.
5. `common/mappers`: convierte request a entity y entity a response.
6. `services`: define metodos del caso de uso.
7. `services/impl`: implementa reglas y transacciones.
8. `controllers`: expone endpoints REST.
9. `exceptions`: reutiliza las existentes.
10. `application.properties` y `.env`: verifica PostgreSQL.

## 2. Orden Recomendado De Desarrollo

Primero haz que compile con el CRUD basico:

1. Entity
2. Repository
3. Request DTO
4. Response DTO
5. Mapper
6. Service interface
7. Service implementation
8. Controller
9. Exceptions
10. Filtros y reglas extra

La idea es tener un endpoint funcionando rapido y luego mejorar.

## 3. Partes Que Debes Reutilizar

Reutiliza sin miedo:

- `GeneralResponse`
- `ApiErrorResponse`
- `ResponseBuilder`
- `ResourceNotFoundException`
- `BusinessRuleException`
- `GlobalExceptionHandler`
- estructura de `ItemController`
- estructura de `ItemServiceImpl`
- patron de `ItemMapper`

Normalmente solo cambias nombres y campos.

## 4. Errores A Evitar

Evita estos errores frecuentes:

- poner reglas de negocio en el controller
- devolver entidades JPA directamente si ya tienes DTOs
- olvidar `@Valid` en el controller
- olvidar validaciones en DTOs
- olvidar `@Transactional` en metodos de escritura
- devolver `null` cuando no existe un registro
- no manejar duplicados
- usar rutas con verbos como `/create` si te piden REST limpio
- olvidar que el usuario de PostgreSQL necesita permiso para crear la base de datos
- escribir mal variables del `.env`
- usar `GenerationType.UUID` si el enunciado espera `Long`

## 5. Que Suele Evaluar La Catedra

Normalmente revisan:

- arquitectura por capas
- uso correcto de anotaciones Spring
- CRUD completo
- DTOs separados de entidades
- validaciones con Jakarta Validation
- reglas de negocio en service
- manejo de errores
- codigos HTTP correctos
- conexion a PostgreSQL
- uso de JPA Repository
- filtros u ordenamiento si el enunciado lo pide
- claridad y orden del codigo

## 6. Como Adaptar Rapidamente A Cualquier Contexto

Ejemplo: cambiar `Item` a `Book`.

1. Entidad:
   - `Item` -> `Book`
   - tabla `items` -> `books`
   - campos: `title`, `author`, `isbn`, `active`

2. DTOs:
   - `CreateItemRequest` -> `CreateBookRequest`
   - `UpdateItemRequest` -> `UpdateBookRequest`
   - `ItemResponse` -> `BookResponse`

3. Repository:
   - `ItemRepository extends JpaRepository<Item, Long>`
   - cambiar a `BookRepository extends JpaRepository<Book, Long>`
   - agregar `existsByIsbn`

4. Mapper:
   - copiar campo por campo
   - usar `trim()` en strings importantes

5. Service:
   - reglas como ISBN unico, paginas mayor a cero, anio no futuro
   - mantener `findById` con `orElseThrow`

6. Controller:
   - ruta `/items` -> `/books`
   - mensajes de respuesta
   - parametros de filtro

## Plantilla Mental Para Reglas De Negocio

Usa este patron:

```java
private void validateSomething(...) {
    if (condicionInvalida) {
        throw new BusinessRuleException("Mensaje claro");
    }
}
```

Y llamalo desde `create`, `update`, `delete` o `patch`.

## Plantilla Mental Para Buscar Por Id

```java
private Entity findEntityById(Long id) {
    return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
}
```

## Plantilla Mental Para Filtros Simples

Sin `Specifications`, sin QueryDSL:

```java
if (name != null && active != null) {
    return repository.findByNameContainingIgnoreCaseAndActive(name, active);
}

if (name != null) {
    return repository.findByNameContainingIgnoreCase(name);
}

if (active != null) {
    return repository.findByActive(active);
}

return repository.findAll();
```

## Checklist Final Antes De Entregar

- El proyecto compila.
- La base de datos existe o el usuario tiene permiso para crearla automaticamente.
- `.env` tiene credenciales correctas.
- `application.properties` usa `ddl-auto=update`.
- Los endpoints principales responden.
- Las validaciones devuelven `400`.
- Los no encontrados devuelven `404`.
- Las reglas de negocio devuelven error controlado.
- No hay logica importante en controller.
- Los nombres de clases coinciden con el dominio del enunciado.

sudo fuser -k 8080/tcp
