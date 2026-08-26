# Teslo Shop API

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/spring/spring-original.svg" height="35" alt="Spring Boot" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg" height="35" alt="Java" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/postgresql/postgresql-original.svg" height="35" alt="PostgreSQL" />
</p>

<p align="center">
  API RESTful de e-commerce <strong>Teslo</strong>, portada a Spring Boot desde NestJS.<br />
  Autenticación JWT, CRUD de productos, subida de archivos y seed de demostración.
</p>

---

## Descripción

**Teslo Shop** es el backend de una tienda online de ropa. Expone endpoints para autenticación, catálogo de productos, gestión de archivos (imágenes y PDF) y un seed que carga usuarios y productos de prueba.

La API usa Spring Security con JWT, validación de datos, documentación OpenAPI (Swagger UI) y almacenamiento de archivos en Google Cloud Storage.

## Características

- **Autenticación JWT** — Registro, login y rutas protegidas por rol (`user`, `super`, `admin`).
- **CRUD de productos** — Listado paginado, búsqueda por slug o UUID, filtros por género.
- **Subida de archivos** — Imágenes de producto (`jpg`, `jpeg`, `png`, `webp`, máx. 5 MB) y PDF en GCS.
- **Seed de datos** — Reinicia usuarios y catálogo con un solo endpoint.
- **Rate limiting** — Límite in-memory por IP (429 + `Retry-After` al superar la cuota).
- **Swagger UI** — Documentación interactiva lista al arrancar.
- **Docker Compose** — PostgreSQL 16 listo para desarrollo local.

## Credenciales de demo

Creadas por el seed. Contraseña: `Abc123` para ambos.

| Email              | Roles           |
| ------------------ | --------------- |
| `admin@google.com` | `admin`         |
| `super@google.com` | `user`, `super` |

## Endpoints principales

Todos llevan el prefijo `/api`.

| Módulo   | Ruta base   | Descripción                                     |
| -------- | ----------- | ----------------------------------------------- |
| Auth     | `/auth`     | Register, login, check-status y rutas privadas  |
| Products | `/products` | Listado, búsqueda, crear, actualizar y eliminar |
| Files    | `/files`    | Subida y descarga de imágenes y PDF             |
| Seed     | `/seed`     | Reinicia usuarios y productos                   |

Ejemplo de login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@google.com","password":"Abc123"}'
```

Peticiones protegidas:

```
Authorization: Bearer <token>
```

## Stack tecnológico

| Tecnología                                                          | Versión |
| ------------------------------------------------------------------- | ------- |
| [Spring Boot](https://spring.io/projects/spring-boot)               | 3.5     |
| [Java](https://openjdk.org/)                                        | 21      |
| [PostgreSQL](https://www.postgresql.org/)                           | 16      |
| [Spring Security](https://spring.io/projects/spring-security) + JWT | —       |
| [springdoc-openapi](https://springdoc.org/)                         | —       |
| [Maven](https://maven.apache.org/)                                  | 3.9     |

**Patrones usados:** arquitectura por módulos, Spring Data JPA, Bean Validation, rate limit in-memory.

## Estructura del proyecto

```
src/main/java/com/teslo/shop/
├── auth/        # JWT, login/register, RoleGuard
├── common/      # DTOs compartidos y excepciones
├── config/      # Security, CORS, OpenAPI, properties
├── files/       # Subida y servicio de imágenes (GCS)
├── products/    # CRUD de productos
├── ratelimit/   # Rate limit in-memory por IP
├── seed/        # Seed de base de datos
└── TesloShopApplication.java
```

## Instalación local

### Requisitos

- JDK 21+
- Maven 3.9+ (o el wrapper `./mvnw`)
- Docker (PostgreSQL vía Docker Compose)

### Clonar e instalar

```bash
git clone https://github.com/miguel-camara/spring-teslo-shop.git
cd spring-teslo-shop
```

Copia las variables de entorno:

```bash
cp .env.template .env
```

Levanta la base de datos:

```bash
docker compose up -d
```

Arranca la aplicación (puerto **8080**):

```bash
./mvnw spring-boot:run
```

La API queda en [http://localhost:8080/api](http://localhost:8080/api).

Swagger UI: [http://localhost:8080/api/swagger-ui.html](http://localhost:8080/api/swagger-ui.html)

Carga el seed (borra datos existentes):

```bash
curl http://localhost:8080/api/seed
```

## Scripts disponibles

| Comando                  | Descripción            |
| ------------------------ | ---------------------- |
| `./mvnw spring-boot:run` | Levantar la aplicación |
| `./mvnw package`         | Generar el JAR         |
| `./mvnw test`            | Ejecutar pruebas       |

## Autor

[Miguel Cámara](https://github.com/miguel-camara)
