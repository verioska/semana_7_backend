# Minimarket Plus Backend

Backend Spring Boot para la gestion de productos, categorias, carrito, inventario, ventas y usuarios.

## Requisitos

- Java 17
- Maven 3.9 o superior

## Ejecutar el proyecto

```bash
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
export PATH="$JAVA_HOME/bin:$PATH"
mvn spring-boot:run
```

La aplicacion queda disponible en:

```text
http://localhost:8080
```

## Swagger UI

La documentacion interactiva generada con OpenAPI se puede revisar en:

```text
http://localhost:8080/swagger-ui.html
```

El contrato JSON de OpenAPI se puede descargar desde:

```text
http://localhost:8080/v3/api-docs
```

## Endpoints principales documentados

- `GET /api/productos`
- `GET /api/productos/{id}`
- `POST /api/productos`
- `PUT /api/productos/{id}`
- `DELETE /api/productos/{id}`
- `GET /api/carrito`
- `GET /api/carrito/{id}`
- `POST /api/carrito`
- `PUT /api/carrito/{id}`
- `DELETE /api/carrito/{id}`
- `GET /api/categorias`
- `GET /api/inventario`
- `GET /api/ventas`
- `GET /api/usuarios`

## Validacion

Para compilar y ejecutar las pruebas:

```bash
mvn test
```

Para exportar el contrato OpenAPI:

```bash
curl http://localhost:8080/v3/api-docs -o openapi-minimarket-plus.json
```
