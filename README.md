# CallSAS

Prototipo académico para gestionar citas de especialista. La aplicación funciona de forma local y utiliza datos ficticios.

## Tecnologías

- Java 21
- Spring Boot 3.5.8
- Spring MVC
- Spring Data JPA
- H2
- Thymeleaf

## Ejecutar

Desde la carpeta del proyecto:

```powershell
.\mvnw.cmd spring-boot:run
```

La aplicación se inicia en `http://localhost:8080`.

## Interfaz web

Abre `http://localhost:8080/citas` para gestionar las citas.

La interfaz permite:

- Consultar el listado de citas.
- Crear una cita.
- Editar una cita.
- Eliminar una cita.

Las vistas están en `src/main/resources/templates/citas`. Se ha mantenido una presentación sencilla, con una tabla y formularios HTML.

## Backend

La estructura principal es:

- `model/Cita.java`: entidad JPA.
- `model/EstadoCita.java`: estados posibles.
- `model/RepositoryCita.java`: repositorio que extiende `JpaRepository`.
- `model/CitaService.java`: operaciones de consulta, alta, modificación y borrado.
- `controller/CitaController.java`: API REST.
- `controller/CitaViewController.java`: rutas de las páginas Thymeleaf.

## Rutas de la interfaz

| Operación | Método | Ruta |
|---|---|---|
| Listar citas | GET | `/citas` |
| Mostrar formulario | GET | `/citas/nueva` |
| Guardar cita | POST | `/citas/guardar` |
| Editar cita | GET | `/citas/editar/{id}` |
| Eliminar cita | POST | `/citas/eliminar/{id}` |

## API REST

Todas las rutas utilizan el prefijo `/api/citas`.

| Operación | Método | Ruta |
|---|---|---|
| Listar citas | GET | `/api/citas` |
| Consultar una cita | GET | `/api/citas/{id}` |
| Crear cita | POST | `/api/citas` |
| Modificar cita | PUT | `/api/citas/{id}` |
| Eliminar cita | DELETE | `/api/citas/{id}` |

## Base de datos H2

Abrir `http://localhost:8080/h2` y utilizar:

- JDBC URL: `jdbc:h2:file:./database`
- User Name: `sa`
- Password: dejar vacío

La base de datos se guarda localmente en `database.mv.db`. Ese fichero está excluido de Git.

Los estados admitidos son `PENDIENTE`, `ACEPTADA` y `CANCELADA`.

## Pruebas

```powershell
.\mvnw.cmd clean test
```

El proyecto no se conecta a DIRAYA ni a ningún sistema externo. No se deben introducir datos sanitarios reales.
