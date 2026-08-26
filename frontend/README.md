# Tesloshop Angular

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/angular/angular-original.svg" height="35" alt="Angular" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/tailwindcss/tailwindcss-original.svg" height="35" alt="Tailwind CSS" />
  &nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/typescript/typescript-original.svg" height="35" alt="TypeScript" />
</p>

<p align="center">
  Tienda de ropa online con catálogo para <strong>hombre</strong>, <strong>mujer</strong> y <strong>niño</strong>.<br />
  Frontend en <strong>Angular</strong> conectado a un backend propio en <strong>NestJS</strong>.
</p>

<p align="center">
  <a href="https://teslo-shop-app-miguel.netlify.app/#/">Ver demo en vivo</a>
</p>

---

## Descripción

**Tesloshop Angular** es una aplicación de e-commerce de ropa. Permite explorar productos por género, ver el detalle de cada artículo, iniciar sesión o registrarse, y administrar el catálogo desde un panel de administración.

La interfaz usa **Tailwind CSS** y **daisyUI**. El frontend consume una API propia hecha con **Spring Boot**.

## Características

- **Catálogo por género** — Secciones de productos para hombre, mujer y niño.
- **Detalle de producto** — Página con información, imágenes y carrusel.
- **Login** — Inicio de sesión para usuarios registrados.
- **Register** — Alta de nuevos usuarios.
- **Panel Admin** — Superusuario con listado, edición y creación de productos.
- **Paginación** — Navegación por páginas en listados de productos.
- **Rutas protegidas** — Guards para auth y acceso de administrador.

## Capturas

![Home / catálogo](public/screens/1.webp)

![Listado de productos](public/screens/2.webp)

![Detalle de producto](public/screens/3.webp)

![Login](public/screens/4.webp)

![Register](public/screens/5.webp)

![Panel admin](public/screens/6.webp)

## Stack tecnológico

| Tecnología                                    | Versión     |
| --------------------------------------------- | ----------- |
| [Angular](https://angular.dev/)               | 21          |
| [Tailwind CSS](https://tailwindcss.com/)      | 4           |
| [daisyUI](https://daisyui.com/)               | 5           |
| [TypeScript](https://www.typescriptlang.org/) | 5.9         |
| Backend                                       | Spring Boot |

**Patrones usados:** componentes standalone, Angular Signals, lazy loading de rutas, guards e interceptors.

## Estructura del proyecto

```
src/app/
├── admin-dashboard/       # Panel de administración
│   ├── layouts/
│   └── pages/             # Listado y edición de productos
├── auth/                  # Login, registro, guards e interceptor
│   ├── guards/
│   ├── interceptors/
│   ├── pages/
│   └── services/
├── products/              # Componentes, servicios y pipes de productos
│   ├── components/        # Card, carousel, table
│   ├── pipes/
│   └── services/
├── shared/                # Loading, paginación, errores de formulario
├── store-front/           # Tienda pública
│   ├── components/        # Navbar
│   ├── layouts/
│   └── pages/             # Home, género, detalle, 404
└── utils/
```

## Instalación local

Clona el repositorio:

```bash
git clone https://github.com/miguel-camara/tesloshop-angular.git
cd tesloshop-angular
```

Instala las dependencias:

```bash
npm install
```

Configura el entorno. Los archivos ya existen en `src/environments/`. Ajusta `baseUrl` según tu backend:

| Archivo                      | Uso                         |
| ---------------------------- | --------------------------- |
| `environment.ts`             | Producción / API desplegada |
| `environment.development.ts` | Desarrollo local            |

Variable requerida:

```ts
export const environment = {
  baseUrl: 'http://localhost:8080/api', // o la URL de tu API Spring Boot
};
```

> El backend Spring Boot debe estar en ejecución para que la app funcione correctamente.

Inicia el servidor de desarrollo:

```bash
npm run start
```

Abre [http://localhost:4200](http://localhost:4200) en el navegador.

## Scripts disponibles

| Comando         | Descripción                                    |
| --------------- | ---------------------------------------------- |
| `npm run start` | Servidor de desarrollo con recarga en caliente |
| `npm run build` | Build de producción                            |
| `npm run watch` | Build en modo desarrollo con watch             |
| `npm test`      | Ejecutar pruebas unitarias                     |

## Demo

🔗 [https://teslo-shop-app-miguel.netlify.app/#/](https://teslo-shop-app-miguel.netlify.app/#/)

## Autor

[Miguel Cámara](https://github.com/miguel-camara)
