# Estructura del proyecto R3 – Mini‑portal web de matrícula

Este documento explica brevemente el propósito de cada carpeta/archivo para que el alumnado se sitúe rápido en el proyecto.

## Raíz del proyecto

- `README.md` → Explicación general del proyecto base.
- `TODO.md` → Lista de tareas a realizar (guía tipo checklist).
- `pom.xml` → Configuración Maven (dependencias, versión de Java, etc.).
- `.vscode/` → Configuración opcional recomendada para Visual Studio Code.
- `docs/` → Documentación adicional del reto.

## Carpeta `docs/`

- `R3_enunciado.md` → Aquí se pegará el enunciado completo en Markdown.
- `Estructura_Proyecto.md` → Este propio documento.

## Carpeta `src/main/java/es/dam/r3/`

- `App.java` → Punto de entrada de la aplicación. Sirve como lanzador de pruebas o menú principal.
- `dao/HibernateUtil.java` → Clase de utilidad para configurar y obtener la `SessionFactory`/`EntityManagerFactory`.
- `entity/` → Paquete con las entidades del dominio (`Alumno`, `Asignatura`, `Matricula`, ...).
- `repository/` → Paquete con las clases de acceso a datos (CRUD, consultas específicas, etc.).

## Carpeta `src/main/resources/`

- `META-INF/persistence.xml` → Fichero de configuración JPA/Hibernate. Define la unidad de persistencia y la conexión a la BD.

## Carpeta `src/test/java/es/dam/r3/`

- `AppTest.java` → Clase de prueba básica (se puede ampliar con más tests unitarios).

El objetivo es que el alumnado se centre en:

1. Comprender la estructura de un proyecto con capas (entidades, repositorios, lógica).
2. Configurar correctamente Hibernate/JPA.
3. Implementar el flujo de matrícula utilizando las entidades y repositorios.
