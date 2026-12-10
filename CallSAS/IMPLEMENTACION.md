# Cómo incorporar este backend a CallSAS

1. Haz una copia de seguridad o crea una rama nueva en Git.
2. Descarga o clona tu repositorio CallSAS.
3. Sustituye el `pom.xml` y el contenido de `src` por los de este proyecto, conservando el repositorio Git (`.git`).
4. Comprueba que no quedan las clases de ejemplo `Persona`, `Cuenta`, `HelloController`, `PersonaController` ni `CuentaController`.
5. Comprueba que `mvnw`, `mvnw.cmd` y `.mvn/wrapper/maven-wrapper.properties` están en la raíz.
6. Ejecuta `mvnw.cmd clean test` y después `mvnw.cmd spring-boot:run`.
7. Prueba las rutas CRUD descritas en `README.md`.
8. Sube los cambios a una rama propia y abre un Pull Request hacia `main`.

No copies `database.mv.db` del proyecto de clase: contiene datos de prueba y no es necesario. El archivo H2 de CallSAS se creará al arrancar la aplicación.
