# Frontend Thymeleaf

La interfaz web se ha mantenido intencionadamente sencilla para el alcance de la práctica.

## Pantallas

- `citas/lista.html`: muestra las citas en una tabla y permite crear, editar o eliminar.
- `citas/formulario.html`: formulario compartido para crear y modificar una cita.

No se ha añadido una pantalla de detalle independiente ni opciones de búsqueda, filtros o estadísticas.

## Controlador

`CitaViewController` devuelve las vistas Thymeleaf y utiliza `CitaService` para acceder a las operaciones del backend.

La API REST de `CitaController` se mantiene separada y sigue disponible bajo `/api/citas`.

## Probar

Arrancar la aplicación y abrir `http://localhost:8080/citas`.
