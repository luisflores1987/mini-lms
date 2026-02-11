# mini-lms

Este README contiene instrucciones precisas para ejecutar el proyecto en local, los endpoints core, supuestos y decisiones técnicas tomadas durante el desarrollo.

---

## Contenido rápido
- Requisitos
- Compilar y ejecutar (PowerShell)
- Ejecutar tests
- Datos precargados (seed) y H2 Console
- Endpoints CORE (públicos y protegidos) con ejemplos
- Supuestos y decisiones técnicas
- Problemas comunes y soluciones rápidas
- Próximos pasos recomendados

---

## 1) Requisitos
- Java 17+ (OpenJDK o Oracle JDK)
- Git
- Windows PowerShell (instrucciones aquí son para PowerShell)
- Conexión a Internet la primera vez (para descargar dependencias)
- Gradle Wrapper incluido (`gradlew.bat`)

---

## 2) Pasos exactos para compilar y ejecutar (PowerShell)
Abre PowerShell en la carpeta del proyecto (ejemplo):

```powershell
cd "D:\Proyectos\Autenticacion\Back\mini-lms"
```

Compilar el proyecto:

```powershell
.\\gradlew.bat clean build
```

Arrancar la aplicación con Gradle (será accesible en http://localhost:8080):

```powershell
.\\gradlew.bat bootRun
```

Alternativa: ejecutar JAR generado por el build:

```powershell
java -jar .\build\libs\mini-lms-0.0.1-SNAPSHOT.jar
```

---

## 3) Ejecutar tests
Ejecutar todos los tests:

```powershell
.\gradlew.bat test
```

Ejecutar una clase de test específica (ejemplo):

```powershell
.\gradlew.bat test --tests edu.utp.minilms.app.service.EnrollmentServiceTest
```

---

## 4) Datos precargados (seed)
- El seed está en `src/main/java/edu/utp/minilms/app/config/DataInitializer.java`.
- Al iniciar la app (si la BD está vacía) se crean:
  - Usuario: `luis` / `1234` (rol `USER`)
  - 6 cursos y 4 tareas por curso (24 tareas en total)
- La BD por defecto es H2 en memoria: `jdbc:h2:mem:minilms-db` (datos se pierden al parar la app).

---

## 5) H2 Console (desarrollo)
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:minilms-db`
- User: `sa` (sin password por defecto)

> Nota: `SecurityConfig` ya permite `/h2-console/**` en dev.

---

## 6) Configuración principal
Archivo: `src/main/resources/application.yml`

Valores importantes:
- `server.port`: 8080
- `jwt.secret`: my-super-secret-key-my-super-secret-key (reemplazar en producción)
- `jwt.expiration`: 3600000 (ms)
- H2 console: enabled
- JPA: `ddl-auto: update`, `show-sql: true`

---

## 7) Cómo obtener token JWT (PowerShell)
Obtener token con `Invoke-RestMethod` (PowerShell):

```powershell
$body = @{ username = "luis"; password = "1234" } | ConvertTo-Json
$resp = Invoke-RestMethod -Uri http://localhost:8080/auth/login -Method Post -Body $body -ContentType "application/json"
$token = $resp.token
$token
```

Ejemplo con `curl.exe` (PowerShell):

```powershell
$token = (curl.exe -s -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d '{"username":"luis","password":"1234"}' | ConvertFrom-Json).token
```

---

## 8) Endpoints CORE
A continuación los endpoints más importantes, separados por públicos y protegidos.

PÚBLICOS (no requieren token):

- POST `/auth/login`
  - Body: `{ "username": "luis", "password": "1234" }`
  - Response: `{ "token": "<JWT>" }`

- GET `/courses` (paginado)
  - Query: `?page=0&size=10`
  - Response: `Page<CourseResponse>`

- GET `/courses/{id}`
  - Response: detalle del curso

- GET `/courses/{courseId}/tasks` (paginado)
  - Query: `?page=0&size=10`
  - Response: `Page<TaskEntity>`

- GET `/courses/{courseId}/tasks/{taskId}`
  - Response: `TaskEntity` (valida que la tarea pertenezca al curso)

PROTEGIDOS (requieren JWT en header `Authorization: Bearer <token>`):

- Inscripciones (usuario autenticado):
  - GET `/me/enrollments` → mis cursos
  - POST `/me/enrollments/{courseId}` → inscribirme
  - DELETE `/me/enrollments/{courseId}` → desinscribirme

- Progreso de tareas (por usuario):
  - GET `/me/tasks?courseId={id}` → ver tareas del curso con mi estado
    - Response: `List<TaskProgressDTO>` con `{ taskId, title, description, completed }`
  - POST `/me/tasks/{taskId}/complete` → marcar tarea completada
  - DELETE `/me/tasks/{taskId}/complete` → desmarcar (pendiente)

---

## 9) Ejemplos rápidos (PowerShell)

Obtener token:

```powershell
$body = @{ username = "luis"; password = "1234" } | ConvertTo-Json
$resp = Invoke-RestMethod -Uri http://localhost:8080/auth/login -Method Post -Body $body -ContentType "application/json"
$token = $resp.token
```

Llamada protegida — ver mis tareas con progreso:

```powershell
$headers = @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/me/tasks?courseId=1" -Headers $headers -Method Get
```

Marcar tarea como completada (curl):

```powershell
curl.exe -X POST "http://localhost:8080/me/tasks/1/complete" -H "Authorization: Bearer $token"
```

---

## 10) Códigos HTTP esperados
- `200 OK` — petición correcta (GET, POST/DELETE sin body en este proyecto)
- `201 Created` — (si se implementara creación con Location; actualmente no usado)
- `400 Bad Request` — validaciones (p. ej. inscribir duplicado devuelve IllegalStateException)
- `401 Unauthorized` — sin token en endpoints `/me/**`
- `403 Forbidden` — token válido pero sin permisos (si se implementan roles)
- `404 Not Found` — recurso no encontrado
- `500 Internal Server Error` — errores no manejados (se recomienda agregar `@ControllerAdvice`)

---

## 11) Supuestos y decisiones técnicas
- Arquitectura por capas: `Controller → Service → Repository` para separación de responsabilidades.
- Seguridad: JWT stateless. `JwtAuthenticationFilter` extrae `username` y lo coloca en `SecurityContext`.
- Passwords: `BCryptPasswordEncoder` (ver `SecurityConfig`).
- No se usa Lombok: se privilegió código explícito (getters/setters).
- Base de datos: H2 en memoria para desarrollo y pruebas. En producción usar Postgres/MySQL.
- Seeds: `DataInitializer` crea usuario `luis` y cursos/tareas sólo si no existen.
- Unique constraints en DB para evitar duplicados: `enrollments(user_id, course_id)` y `user_task_progress(user_id, task_id)`.
- Excepciones simples (`RuntimeException`, `IllegalStateException`) — se recomienda normalizar con `@ControllerAdvice`.

---

## 12) Mejoras recomendadas (próximos pasos)
- Añadir `@ControllerAdvice` global para responses de error homogéneas (400/404/409/500).
- Añadir OpenAPI/Swagger para documentar la API automáticamente.
- Cambiar `jwt.secret` a variable de entorno o vault en producción.
- Migrar a Postgres en producción.
- Añadir tests de integración (arrancar contexto con H2) y más cobertura.
- Implementar roles más finos (ADMIN/USER) y autorización sobre recursos.

---

## 13) Problemas comunes y soluciones rápidas
- Error: `java` no encontrado → asegurar `JAVA_HOME` y `java -version` >= 17.
- Puerto 8080 ocupado → cambiar `server.port` en `application.yml`.
- Token inválido / missing → enviar header `Authorization: Bearer <token>`.
- H2 console no abre → revisar `application.yml` y que la app esté corriendo.

---

## 14) Contacto / referencias
- Código principal: `src/main/java/edu/utp/minilms/app/`
- Data initializer: `src/main/java/edu/utp/minilms/app/config/DataInitializer.java`
- Pruebas unitarias: `src/test/java/edu/utp/minilms/app/service/`

---

Si quieres, puedo:
- Añadir un `@ControllerAdvice` para manejo de errores y ejemplos de payload de error,
- Añadir un `openapi`/`springdoc` para exponer Swagger UI, o
- Ajustar el README para un despliegue Docker/Heroku/Postgres.
