# RentCar (Producto 2)

Aplicación Spring Boot MVC con Thymeleaf para la gestión de alquiler de vehículos.

## Tecnologías
- Java 21, Spring Boot 4.0.3 (MVC, Thymeleaf, Data JPA)
- MySQL 8 (runtime) / H2 (runtime opcional)
- Maven Wrapper

## Configuración por defecto
- Puerto: `8081`
- Base de datos: `rentcar_db`
- Credenciales MySQL: `root / 1234`
- URL JDBC local: `jdbc:mysql://localhost:3306/rentcar_db?useSSL=false&serverTimezone=UTC`
- Semillas: `src/main/resources/data.sql` (cargan siempre: `spring.sql.init.mode=always`)

## Ejecutar en local (sin Docker)
```powershell
cd "c:\Users\sergio.gomezg\Desktop\UOC DAW\Back End JAVA\Producto 2\RentCar - Primer MVC P2\rentcar"
./mvnw spring-boot:run
```
Abrir en navegador: http://localhost:8081

## Ejecutar con Docker Compose
Requisitos: Docker Desktop.

```powershell
cd "c:\Users\sergio.gomezg\Desktop\UOC DAW\Back End JAVA\Producto 2\RentCar - Primer MVC P2\rentcar"
docker compose up --build
```
- App: http://localhost:8081
- MySQL expuesto en `localhost:3310` (host) -> contenedor `3306` (usuario `root`, pass `1234`, DB `rentcar_db`).

Para parar y limpiar contenedores/volúmenes:
```powershell
docker compose down -v
```

## Conexión con HeidiSQL / cliente SQL
- Host: `127.0.0.1`
- Puerto: `3310` (si usas Docker Compose de este repo)
- Usuario: `root`
- Password: `1234`
- Base de datos: `rentcar_db`

## Notas
- El build de Docker usa multistage: compila con Maven y empaqueta el jar `rentcar-0.0.1-SNAPSHOT.jar`.
- Puedes sobreescribir la URL de la base de datos y credenciales con variables de entorno (`SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`).
