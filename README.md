# API REST Dinosaurios (Spring Boot 3.5 / Java 21)

Adaptación del proyecto `ApiRestSegundoDAM-main`: misma organización por capas (entidad, repositorio, servicio, controlador, DTO y manejo de errores) y validación de JWT **emitido por otra API**. No incluye usuarios, login ni registro.

## Esquema PostgreSQL real

Se utiliza **la tabla ya existente**, sin crear ni modificar nada:

```sql
CREATE SCHEMA IF NOT EXISTS dinosaruios;
CREATE TABLE IF NOT EXISTS dinosaruios."Dinosaurios" (
  "Id" TEXT PRIMARY KEY,
  "Nombre" TEXT NOT NULL,
  "Especie" TEXT NOT NULL,
  "Peso" DOUBLE PRECISION NOT NULL
);
```

La entidad JPA respeta exactamente el esquema `dinosaruios`, las mayúsculas entrecomilladas de tabla/columnas, `String` para `Id` y `Double` para `Peso`. El ID se genera en Java mediante `UUID.randomUUID().toString()` antes de insertar, como equivalente al `gen_random_uuid()::text` de tu ejemplo SQL. No hay secuencia ni identidad numérica. Se mantiene `ddl-auto: validate`.

La base `powersync_storage` **no es** la base de datos de los dinosaurios: apunta `DB_URL` a la base donde ejecutaste `CREATE SCHEMA` y `CREATE TABLE`. `ALTER SYSTEM SET wal_level = logical` pertenece a la configuración de replicación de PostgreSQL, no es requisito para arrancar esta API REST; si usas PowerSync, conserva la configuración y publicación existentes.

## Configuración

En Rider/IntelliJ, establece variables de entorno: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `DB_SCHEMA`, `JWT_SECRET` y opcionalmente `JWT_ISSUER`. Consulta `.env.example`.

- `DB_URL` apunta a la base **existente** que contiene los dinosaurios.
- `DB_SCHEMA` por defecto es `dinosaruios`.
- `JWT_SECRET` debe ser exactamente la clave HMAC Base64 que usa la API de autenticación, de al menos 32 bytes decodificados.
- `JWT_ISSUER` debe coincidir con `iss` en los tokens (`AutenticacionJWTOracle` por defecto).
- Se esperan tokens HS256 con claim `rol` igual a `USER` o `ADMIN`.

No se crea ninguna base de datos ni tabla. No se incluyen migraciones Flyway para evitar tocar el esquema ya existente.

Ejecutar local: `mvn spring-boot:run` (con variables de entorno definidas). Para Docker Compose, configura `.env` junto al `compose.yaml`; la URL debe apuntar a PostgreSQL accesible **desde el contenedor**, no a `localhost` si la BD está fuera.

## Endpoints

| Método | Ruta | Permiso |
|---|---|---|
| GET | `/api/dinosaurios` | USER o ADMIN |
| GET | `/api/dinosaurios/{id}` | USER o ADMIN |
| POST | `/api/dinosaurios` | ADMIN |
| PUT | `/api/dinosaurios/{id}` | ADMIN |
| DELETE | `/api/dinosaurios/{id}` | ADMIN |

Ejemplo POST/PUT:

```json
{"nombre":"Rex","especie":"Tiranosaurio","peso":7000}
```

En Postman importa `postman/api-dinosaurios.postman_collection.json`, configura la variable `token` con el JWT de la otra API y ejecuta la petición `GET /api/dinosaurios`. Postman añade automáticamente `Authorization: Bearer <token>`.

**Nota:** La API fuente tenía DTOs `auth` sin implementación activa; no se han trasladado. Se ha conservado la validación del JWT, sin emisión de tokens. No se guardan secretos en el repositorio.

## Ejemplo de respuesta

```json
[{"id":"a5f3b2cc-1234-4567-890a-abcdef012345","nombre":"Rex","especie":"Tiranosaurio","peso":7000.0}]
```

Los IDs de la URL son cadenas UUID, no números. Para consultar un dinosaurio existente, copia su `id` de `GET /api/dinosaurios`.
