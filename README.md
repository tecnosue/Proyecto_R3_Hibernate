# R3 – Mini-portal web de matrícula DAM con Hibernate (JPA)

Este repositorio contiene la **base del proyecto** para el reto R3: _Mini‑portal web de matrícula DAM con Hibernate (JPA)_.  
Está preparado para abrir directamente en **VS Code** como proyecto Maven de Java.

> ⚠️ Nota importante  
> El enunciado detallado del reto (todos los puntos que se pasaron en HTML) **no está incluido aquí de forma literal** porque no tengo acceso a ese contenido completo en esta sesión.  
> En su lugar, se incluye un fichero `docs/R3_enunciado.md` como plantilla para que pegues ahí el enunciado en Markdown.

## Estructura del proyecto

```text
Proyecto_Base_R3_Hibernate/
├─ README.md
├─ TODO.md
├─ pom.xml
├─ .vscode/
│  ├─ settings.json
│  └─ extensions.json
├─ docs/
│  ├─ R3_enunciado.md
│  └─ Estructura_Proyecto.md
└─ src/
   ├─ main/
   │  ├─ java/
   │  │  └─ es/dam/r3/
   │  │     ├─ App.java
   │  │     ├─ dao/HibernateUtil.java
   │  │     ├─ entity/Alumno.java
   │  │     ├─ entity/Asignatura.java
   │  │     ├─ entity/Matricula.java
   │  │     └─ repository/
   │  │        ├─ AlumnoRepository.java
   │  │        ├─ AsignaturaRepository.java
   │  │        └─ MatriculaRepository.java
   │  └─ resources/
   │     └─ META-INF/persistence.xml
   └─ test/
      └─ java/es/dam/r3/AppTest.java
```

- El código Java está **sembrado de TODOs** para que el alumnado complete:
  - Entidades JPA.
  - Repositorios básicos.
  - Configuración de Hibernate (`HibernateUtil`, `persistence.xml`).
  - Lógica mínima en `App.java` para probar el flujo de alta/listado de matrículas.

## Pasos típicos de uso en el aula (sugerencia)

1. Abrir carpeta `Proyecto_Base_R3_Hibernate` en VS Code.
2. Asegurarse de tener las extensiones recomendadas (Java, Maven) → se sugieren en `.vscode/extensions.json`.
3. Revisar el enunciado en `docs/R3_enunciado.md`.
4. Seguir la lista de tareas de `TODO.md`.
5. Completar los TODO en los ficheros Java.
6. Ejecutar/depurar desde `App.java` o mediante Maven.

Puedes adaptar libremente esta base a tu propia organización (paquetes, nombres de clases, etc.).
