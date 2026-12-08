# Campo-Vet - Backend Spring Boot (GA7-220501096-AA3-EV01)

Gestión de ventas para una veterinaria. Java 21, Spring Boot 4.x, Maven, MySQL, Git/GitHub.

## Módulos
1. **Inventario**: productos y servicios (`/productos`, `/servicios`).
2. **Ventas**: ventas con detalles y descuento automático de inventario (`/ventas`).
3. **Gastos**: `/gastos`.
4. **Usuarios y roles**: `/usuarios`, `/roles`, `/auth/login`.

Las 9 tablas del modelo tienen su entidad (incluidas Factura y ArchivoFactura). Ver `CORRESPONDENCIA_MODELO.md`.

## Ejecución
1. Edita usuario y contraseña de MySQL en `src/main/resources/application.properties`.
2. `mvn spring-boot:run`
3. Prueba con `pruebas_endpoints.http` (VS Code, extensión REST Client) o Postman en `http://localhost:8080`.

## Estructura
```
com.campovet
├── controller   endpoints REST
├── service      lógica de negocio
├── repository   acceso a datos (Spring Data JPA)
├── entity       tablas del modelo relacional
├── dto          objetos de entrada (requests)
├── exception    manejo de errores
└── config       beans y datos iniciales (roles)
```

## Repositorio remoto
https://github.com/USUARIO/REPOSITORIO
