# TODO – R3 Mini‑portal web de matrícula DAM con Hibernate (JPA)

Lista orientativa de tareas para el alumnado.  
Adáptala a tu enunciado oficial si es necesario.

## 1. Preparación del entorno

- [ ] Importar el proyecto en **VS Code** como carpeta de proyecto.
- [ ] Comprobar que se reconocen las dependencias Maven (`pom.xml`).
- [ ] Revisar el fichero `docs/R3_enunciado.md` con las instrucciones del reto.
- [ ] Leer `README.md` y `docs/Estructura_Proyecto.md` para entender la estructura.

## 2. Modelado de entidades

En el paquete `es.dam.r3.entity`:

- [ ] Completar la entidad `Alumno`:
  - [ ] Añadir anotaciones JPA (`@Entity`, `@Table`, `@Id`, etc.).
  - [ ] Definir atributos básicos (id, nombre, apellidos, email, etc.).
  - [ ] Implementar constructores, getters/setters y `toString()`.

- [ ] Completar la entidad `Asignatura`:
  - [ ] Añadir anotaciones JPA.
  - [ ] Definir atributos (id, nombre, curso, etc.).
  - [ ] Implementar constructores, getters/setters y `toString()`.

- [ ] Completar la entidad `Matricula`:
  - [ ] Asociar `Alumno` y `Asignatura` mediante relaciones JPA (`@ManyToOne`, etc.).
  - [ ] Añadir atributos adicionales (fechaMatricula, estado, etc.).
  - [ ] Implementar constructores, getters/setters y `toString()`.

## 3. Configuración de Hibernate/JPA

En `src/main/resources/META-INF/persistence.xml`:

- [ ] Configurar la unidad de persistencia `R3MiniPortalPU`.
- [ ] Indicar el driver y URL de la base de datos (H2, MySQL, etc. según el enunciado).
- [ ] Configurar usuario/contraseña si aplica.
- [ ] Ajustar propiedades (`hibernate.hbm2ddl.auto`, `show_sql`, etc.).

En `es.dam.r3.dao.HibernateUtil`:

- [ ] Completar el patrón `SessionFactory` (o `EntityManagerFactory` si se emplea JPA estándar).
- [ ] Implementar los métodos de utilidad para obtener y cerrar sesiones.

## 4. Repositorios de acceso a datos

En el paquete `es.dam.r3.repository`:

- [ ] Completar `AlumnoRepository` con operaciones CRUD básicas:
  - [ ] `guardar(Alumno alumno)`
  - [ ] `buscarPorId(Long id)`
  - [ ] `listarTodos()`
  - [ ] `eliminar(Alumno alumno)`

- [ ] Completar `AsignaturaRepository` de forma similar.

- [ ] Completar `MatriculaRepository`:
  - [ ] Método para matricular un alumno en una asignatura.
  - [ ] Método para listar matrículas por alumno.
  - [ ] Método para listar matrículas por asignatura.

## 5. Lógica de aplicación (consola o futura web)

En `es.dam.r3.App`:

- [ ] Implementar un flujo mínimo de prueba:
  - [ ] Crear algunos alumnos y asignaturas de prueba.
  - [ ] Matricular alumnos en asignaturas.
  - [ ] Listar en consola las matrículas realizadas.

- [ ] (Opcional) Añadir un menú simple por consola con opciones numeradas.

> Si el enunciado exige interfaz web, este punto se puede sustituir por la capa web (controladores, vistas, etc.).

## 6. Pruebas y comprobaciones

- [ ] Ejecutar la aplicación y comprobar que se crean las tablas en la BD.
- [ ] Verificar que las inserciones y consultas funcionan correctamente.
- [ ] Revisar la salida por consola/logs para detectar posibles errores.
- [ ] Documentar cualquier decisión de diseño adicional en `docs/Estructura_Proyecto.md`.

## 7. Entrega

- [ ] Ejecutar `mvn clean` para limpiar el proyecto antes de comprimir.
- [ ] Comprimir la carpeta del proyecto (sin la carpeta `.mvn` si se desea ahorrar espacio).
- [ ] Subir el `.zip` a la plataforma siguiendo las instrucciones del módulo.
