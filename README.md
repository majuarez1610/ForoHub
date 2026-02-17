# ForoHub

ForoHub es una API REST desarrollada con **Java y Spring Boot** que
permite gestionar un sistema de foros académicos.\
Incluye autenticación basada en **JWT**, manejo de usuarios, cursos,
tópicos y respuestas, siguiendo buenas prácticas de arquitectura REST y
separación por capas.

El proyecto implementa un CRUD completo para tópicos y respuestas,
incluyendo la gestión de soluciones dentro de cada discusión.

------------------------------------------------------------------------

## Tecnologías utilizadas

### Backend

-   Java 17
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   Spring Security
-   JWT (JSON Web Token)
-   Flyway
-   Maven
-   Lombok
-   MySQL / PostgreSQL

------------------------------------------------------------------------

## Arquitectura del Proyecto

El proyecto sigue una arquitectura en capas:

    com.service.ForoHub
    ├── controller
    ├── domain
    │   ├── topic
    │   ├── response
    │   ├── user
    │   └── course
    ├── repository
    ├── service
    └── infra
        └── security

### Capas

-   **Controller** → Manejo de endpoints REST.
-   **Service** → Lógica de negocio.
-   **Repository** → Acceso a datos mediante JPA.
-   **Domain** → Entidades y DTOs.
-   **Infra/Security** → Configuración de seguridad y JWT.

------------------------------------------------------------------------

## Seguridad

La aplicación utiliza autenticación basada en JWT.

Para acceder a los endpoints protegidos se debe enviar el token en el
header:

    Authorization: Bearer {token}

La configuración es: - API Stateless - CSRF deshabilitado -
SessionCreationPolicy.STATELESS

------------------------------------------------------------------------

## Endpoints principales

### Autenticación

    POST /login
    POST /users

------------------------------------------------------------------------

### Tópicos

    POST   /topics
    GET    /topics
    GET    /topics/{id}
    PUT    /topics/{id}
    DELETE /topics/{id}

Listado paginado:

    GET /topics?page=0&size=10

Ordenados por `createdAt ASC`.

------------------------------------------------------------------------

### Respuestas

    POST   /responses
    GET    /responses?topicId={id}
    PUT    /responses/{id}
    PUT    /responses/{id}/solution
    DELETE /responses/{id}

Ejemplo para marcar solución:

``` json
{
  "solution": true
}
```

------------------------------------------------------------------------

## Estados HTTP utilizados

-   200 OK
-   201 Created
-   204 No Content
-   400 Bad Request
-   401 Unauthorized
-   404 Not Found

------------------------------------------------------------------------

## Configuración del proyecto

1.  Clonar el repositorio:

```{=html}
<!-- -->
```
    git clone https://github.com/tu-usuario/forohub.git

2.  Configurar base de datos en `application.properties`:

```{=html}
<!-- -->
```
    spring.datasource.url=${DB_URL}
    spring.datasource.username=${DB_USERNAME}
    spring.datasource.password=${DB_PASSWORD}

    spring.jpa.hibernate.ddl-auto=validate
    spring.jpa.show-sql=true

3.  Ejecutar el proyecto:

```{=html}
<!-- -->
```
    mvn clean install
    mvn spring-boot:run

La aplicación se ejecuta en:

    http://localhost:8080

------------------------------------------------------------------------

## Funcionalidades implementadas

-   Registro de usuarios
-   Autenticación con JWT
-   Creación de tópicos
-   Listado paginado de tópicos
-   Actualización y eliminación de tópicos
-   Creación de respuestas
-   Listado de respuestas por tópico
-   Actualización de respuestas
-   Marcado de solución en respuestas

------------------------------------------------------------------------

## Herramientas utilizadas

-   IntelliJ IDEA
-   Maven
-   Git & GitHub
-   Insomnia / Postman

------------------------------------------------------------------------

## Autor

**Mario Alexis Juarez Anguiano**  
IPN - Unidad Profesional Interdisciplinaria en Ingeniería y Tecnologías Avanzadas (UPIITA) - Ingeniería en Telemática 
Proyecto desarrollado con fines académicos.

------------------------------------------------------------------------

## Nota

Este proyecto fue desarrollado como práctica de arquitectura REST con
Spring Boot, aplicando seguridad JWT, buenas prácticas de diseño y
separación de responsabilidades.
