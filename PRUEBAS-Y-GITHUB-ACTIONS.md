# Pruebas unitarias y GitHub Actions

## Pruebas incluidas

- `CitaTest`: comprueba el estado inicial, getters/setters y el formato de fecha, incluyendo el caso en que la fecha es nula.
- `CitaServiceTest`: prueba las operaciones del servicio y simula `RepositoryCita` con Mockito. No necesita conectarse a H2.

Las pruebas siguen el patrón AAA:
- Arrange: preparar los datos y los mocks.
- Act: ejecutar el método que se está probando.
- Assert: comprobar el resultado y las interacciones.

## Ejecutar las pruebas en Windows

Desde PowerShell, en la carpeta raíz del proyecto:

```powershell
.\mvnw.cmd clean jacoco:prepare-agent test install jacoco:report
```

## Informe JaCoCo

Después de ejecutar correctamente el comando, abre:

`target/site/jacoco/index.html`

El informe muestra la cobertura de líneas y ramas. El objetivo es comprobar la cobertura de `Cita` y `CitaService`; no se debe afirmar que hay un 100 % hasta revisar el informe real.

## GitHub Actions

El workflow está en:

`.github/workflows/maven.yml`

Se ejecuta cuando se hace `push` al repositorio, cuando se crea o actualiza un `pull request`, y también se puede lanzar manualmente desde la pestaña Actions.

Importante: un commit que solo existe en el ordenador no activa GitHub Actions. El commit debe subirse al repositorio remoto con `git push`.

## Nota

La GitHub Action utiliza el Maven Wrapper del proyecto. Si el repositorio no incluye el archivo `.mvn/wrapper/maven-wrapper.jar`, el propio script intenta descargarlo desde Maven Central.
