# Teslo Shop

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/angular/angular-original.svg" height="35" alt="Angular" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/spring/spring-original.svg" height="35" alt="Spring Boot" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg" height="35" alt="Java" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/postgresql/postgresql-original.svg" height="35" alt="PostgreSQL" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/typescript/typescript-original.svg" height="35" alt="TypeScript" />
</p>

<p align="center">
  Tienda de ropa online <strong>full stack</strong>: catálogo para hombre, mujer y niño,<br />
  autenticación JWT, panel de administración y API RESTful.
</p>

<p align="center">
  <a href="https://ejemplo-demo.netlify.app/#/">Ver demo en vivo</a>
</p>

---

## ¿En qué consiste?

**Teslo Shop** es un e-commerce de ropa formado por dos partes que trabajan juntas:

| Parte        | Tecnología                             | Rol                                            |
| ------------ | -------------------------------------- | ---------------------------------------------- |
| **Frontend** | Angular 21 + Tailwind CSS + daisyUI    | Tienda pública, login/registro y panel admin   |
| **Backend**  | Spring Boot 3.5 + Java 21 + PostgreSQL | API REST: auth JWT, productos, archivos y seed |

El usuario navega el catálogo, inicia sesión o se registra. Un administrador gestiona productos (crear, editar, listar) desde el panel. El frontend consume la API Spring Boot; los datos viven en PostgreSQL y las imágenes pueden subirse a Google Cloud Storage.

> **Nota:** URLs de repo, demo y despliegue son de prueba. Sustitúyelas al publicar el repositorio real.

---

## Características

### Frontend (Angular)

- **Catálogo por género** — Hombre, mujer y niño.
- **Detalle de producto** — Información, imágenes y carrusel.
- **Login / Register** — Autenticación de usuarios.
- **Panel Admin** — Listado, edición y creación de productos.
- **Paginación** — Listados paginados.
- **Rutas protegidas** — Guards e interceptors JWT.

### Backend (Spring Boot)

- **Autenticación JWT** — Roles `user`, `super`, `admin`.
- **CRUD de productos** — Paginado, slug/UUID, filtros por género.
- **Subida de archivos** — Imágenes (`jpg`, `jpeg`, `png`, `webp`, máx. 5 MB) y PDF.
- **Seed de datos** — Usuarios y productos de demostración.
- **Rate limiting** — Límite por IP (429 + `Retry-After`).
- **Swagger UI** — Documentación interactiva.
- **Docker Compose** — PostgreSQL 16 para desarrollo local.

---

## Capturas

![Home / catálogo](frontend/public/screens/1.webp)

![Listado de productos](frontend/public/screens/2.webp)

![Detalle de producto](frontend/public/screens/3.webp)

![Login](frontend/public/screens/4.webp)

![Register](frontend/public/screens/5.webp)

![Panel admin](frontend/public/screens/6.webp)

---

## Credenciales de demo

Creadas por el seed del backend. Contraseña: `Abc123` para ambos.

| Email              | Roles           | Uso sugerido      |
| ------------------ | --------------- | ----------------- |
| `admin@google.com` | `admin`         | Panel admin       |
| `super@google.com` | `user`, `super` | Usuario con roles |

---

## Stack tecnológico

### Frontend

| Tecnología                                    | Versión |
| --------------------------------------------- | ------- |
| [Angular](https://angular.dev/)               | 21      |
| [Tailwind CSS](https://tailwindcss.com/)      | 4       |
| [daisyUI](https://daisyui.com/)               | 5       |
| [TypeScript](https://www.typescriptlang.org/) | 5.9     |

**Patrones:** componentes standalone, Angular Signals, lazy loading, guards e interceptors.

### Backend

| Tecnología                                                          | Versión |
| ------------------------------------------------------------------- | ------- |
| [Spring Boot](https://spring.io/projects/spring-boot)               | 3.5     |
| [Java](https://openjdk.org/)                                        | 21      |
| [PostgreSQL](https://www.postgresql.org/)                           | 16      |
| [Spring Security](https://spring.io/projects/spring-security) + JWT | —       |
| [springdoc-openapi](https://springdoc.org/)                         | —       |
| [Maven](https://maven.apache.org/)                                  | 3.9     |

**Patrones:** módulos, Spring Data JPA, Bean Validation, rate limit in-memory.

---

## Estructura del repositorio (ejemplo)

```
tesloshop/
├── frontend/                 # Angular (tienda + admin)
│   └── src/app/
│       ├── admin-dashboard/  # Panel de administración
│       ├── auth/             # Login, registro, guards, interceptor
│       ├── products/         # Cards, carousel, table, servicios
│       ├── shared/           # Loading, paginación, errores
│       ├── store-front/      # Home, género, detalle, 404
│       └── utils/
├── backend/                  # Spring Boot (API)
│   └── src/main/java/com/teslo/shop/
│       ├── auth/             # JWT, login/register
│       ├── products/         # CRUD de productos
│       ├── files/            # Subida de imágenes / PDF
│       ├── seed/             # Datos de demostración
│       ├── ratelimit/        # Rate limit por IP
│       ├── config/           # Security, CORS, OpenAPI
│       └── common/
├── public/screens/           # Capturas del README
├── docker-compose.yml        # PostgreSQL (o dentro de backend/)
└── README.md                 # Este documento
```

Ajusta rutas si frontend y backend viven en repos separados.

---

## Endpoints principales (API)

Prefijo: `/api`

| Módulo   | Ruta base   | Descripción                                    |
| -------- | ----------- | ---------------------------------------------- |
| Auth     | `/auth`     | Register, login, check-status, rutas privadas  |
| Products | `/products` | Listado, búsqueda, crear, actualizar, eliminar |
| Files    | `/files`    | Subida y descarga de imágenes y PDF            |
| Seed     | `/seed`     | Reinicia usuarios y productos                  |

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

---

## Cómo levantar el proyecto

Orden recomendado: **base de datos → backend → seed → frontend**.

### Requisitos

| Herramienta   | Versión mínima    |
| ------------- | ----------------- |
| Node.js / npm | 20+ (recomendado) |
| JDK           | 21+               |
| Maven         | 3.9+ (o `./mvnw`) |
| Docker        | Para PostgreSQL   |
| Angular CLI   | Opcional          |

### 1. Clonar

```bash
git clone https://github.com/miguel-camara/tesloshop.git
cd tesloshop
```

> URL de prueba. Cámbiala por la del repositorio real.

### 2. Backend (API)

```bash
cd backend

# Variables de entorno (valores de ejemplo)
cp .env.template .env
```

Ejemplo de `.env` (prueba):

```env
DB_HOST=localhost
DB_PORT=5432
DB_NAME=teslo_shop
DB_USER=postgres
DB_PASSWORD=postgres
JWT_SECRET=clave-secreta-de-prueba-cambiar-en-produccion
GCS_BUCKET=teslo-shop-files-demo
PORT=8080
```

Levanta PostgreSQL y la API:

```bash
docker compose up -d
./mvnw spring-boot:run
```

| Recurso    | URL                                                                                    |
| ---------- | -------------------------------------------------------------------------------------- |
| API        | [http://localhost:8080/api](http://localhost:8080/api)                                 |
| Swagger UI | [http://localhost:8080/api/swagger-ui.html](http://localhost:8080/api/swagger-ui.html) |

Carga datos de demo (borra datos existentes):

```bash
curl http://localhost:8080/api/seed
```

### 3. Frontend (Angular)

En otra terminal:

```bash
cd frontend
npm install
```

Configura la URL de la API en `src/environments/`:

| Archivo                      | Uso              |
| ---------------------------- | ---------------- |
| `environment.ts`             | Producción       |
| `environment.development.ts` | Desarrollo local |

Ejemplo para desarrollo local (apuntando al Spring Boot):

```ts
export const environment = {
  baseUrl: "http://localhost:8080/api",
};
```

Arranca el servidor:

```bash
npm run start
```

Abre [http://localhost:4200](http://localhost:4200).

Inicia sesión con `admin@google.com` / `Abc123` para entrar al panel admin.

---

## Scripts útiles

### Frontend

| Comando         | Descripción                      |
| --------------- | -------------------------------- |
| `npm run start` | Dev server (recarga en caliente) |
| `npm run build` | Build de producción              |
| `npm run watch` | Build en desarrollo con watch    |
| `npm test`      | Pruebas unitarias                |

### Backend

| Comando                  | Descripción              |
| ------------------------ | ------------------------ |
| `./mvnw spring-boot:run` | Levantar la API          |
| `./mvnw package`         | Generar el JAR           |
| `./mvnw test`            | Ejecutar pruebas         |
| `docker compose up -d`   | PostgreSQL en background |

---

## Flujo rápido de verificación

1. `docker compose up -d` → PostgreSQL OK
2. `./mvnw spring-boot:run` → API en `:8080`
3. `curl http://localhost:8080/api/seed` → usuarios y productos de demo
4. `npm run start` en frontend → app en `:4200`
5. Login con `admin@google.com` / `Abc123` → panel admin visible

---

## Demo

| Recurso       | URL (prueba)                                        |
| ------------- | --------------------------------------------------- |
| Frontend      | https://ejemplo-demo.netlify.app/#/                 |
| API / Swagger | https://ejemplo-api.example.com/api/swagger-ui.html |

---

## Autor

[Miguel Cámara](https://github.com/miguel-camara)
