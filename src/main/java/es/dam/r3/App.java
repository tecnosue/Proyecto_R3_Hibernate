package es.dam.r3;

import es.dam.r3.dao.AlumnoDAO;
import es.dam.r3.dao.ModuloDAO;
import es.dam.r3.entity.Alumno;
import es.dam.r3.entity.Modulo;
import es.dam.r3.util.JPAUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Aplicacion de consola para gestionar matriculas DAM.
 * Operaciones CRUD para Alumnos y Modulos con JPA/Hibernate.
 */
public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AlumnoDAO alumnoDAO = new AlumnoDAO();
    private static final ModuloDAO moduloDAO = new ModuloDAO();

    public static void main(String[] args) {
        System.out.println("\nR3 - Mini-portal de matricula DAM (Hibernate/JPA)");
        System.out.println("=================================================\n");
        
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Opcion: ");
            
            switch (opcion) {
                case 1 -> listarAlumnos();
                case 2 -> listarModulos();
                case 3 -> listarAlumnosConModulos();
                case 4 -> crearAlumno();
                case 5 -> crearModulo();
                case 6 -> matricularAlumno();
                case 7 -> desmatricularAlumno();
                case 8 -> modificarAlumno();
                case 9 -> modificarModulo();
                case 10 -> eliminarAlumno();
                case 11 -> eliminarModulo();
                case 0 -> salir = true;
                default -> System.out.println("Opcion no valida\n");
            }
        }
        
        cerrarAplicacion();
    }

    private static void mostrarMenu() {
        System.out.println("MENU PRINCIPAL");
        System.out.println("--------------");
        System.out.println("1. Listar alumnos");
        System.out.println("2. Listar modulos");
        System.out.println("3. Listar alumnos con sus modulos");
        System.out.println("4. Crear alumno");
        System.out.println("5. Crear modulo");
        System.out.println("6. Matricular alumno en modulo");
        System.out.println("7. Desmatricular alumno de modulo");
        System.out.println("8. Modificar alumno");
        System.out.println("9. Modificar modulo");
        System.out.println("10. Eliminar alumno");
        System.out.println("11. Eliminar modulo");
        System.out.println("0. Salir");
        System.out.println();
    }

    // LISTADOS

    private static void listarAlumnos() {
        System.out.println("\nLISTADO DE ALUMNOS");
        List<Alumno> alumnos = alumnoDAO.listarTodos();
        
        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
        } else {
            System.out.printf("%-5s %-15s %-15s %-25s%n", "ID", "NOMBRE", "APELLIDOS", "EMAIL");
            for (Alumno a : alumnos) {
                System.out.printf("%-5d %-15s %-15s %-25s%n", 
                    a.getId(), a.getNombre(), a.getApellidos(), a.getEmail());
            }
        }
        System.out.println("Total: " + alumnos.size() + " alumno(s)\n");
    }

    private static void listarModulos() {
        System.out.println("\nLISTADO DE MODULOS");
        List<Modulo> modulos = moduloDAO.listarTodos();
        
        if (modulos.isEmpty()) {
            System.out.println("No hay modulos registrados.");
        } else {
            System.out.printf("%-5s %-25s %-10s%n", "ID", "NOMBRE", "CURSO");
            for (Modulo m : modulos) {
                System.out.printf("%-5d %-25s %-10s%n", m.getId(), m.getNombre(), m.getCurso());
            }
        }
        System.out.println("Total: " + modulos.size() + " modulo(s)\n");
    }

    private static void listarAlumnosConModulos() {
        System.out.println("\nALUMNOS Y SUS MODULOS MATRICULADOS");
        System.out.println("(JPQL: SELECT DISTINCT a FROM Alumno a LEFT JOIN FETCH a.modulos)\n");
        
        List<Alumno> alumnos = alumnoDAO.listarTodos();
        
        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
        } else {
            for (Alumno alumno : alumnos) {
                System.out.println(alumno.getId() + " - " + alumno.getNombre() + " " + alumno.getApellidos() 
                    + " (" + alumno.getEmail() + ")");
                
                if (alumno.getModulos().isEmpty()) {
                    System.out.println("   Sin matriculas");
                } else {
                    for (Modulo m : alumno.getModulos()) {
                        System.out.println("   - " + m.getNombre() + " (" + m.getCurso() + ")");
                    }
                }
                System.out.println();
            }
        }
        System.out.println("Total: " + alumnos.size() + " alumno(s)\n");
    }

    // CREAR

    private static void crearAlumno() {
        System.out.println("\nCREAR ALUMNO");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String email = leerTexto("Email: ");
        
        Alumno alumno = new Alumno(nombre, apellidos, email);
        
        try {
            alumnoDAO.guardar(alumno);
            System.out.println("Alumno creado con ID: " + alumno.getId() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void crearModulo() {
        System.out.println("\nCREAR MODULO");
        String nombre = leerTexto("Nombre: ");
        String curso = leerTexto("Curso (ej: 1 DAM, 2 DAM): ");
        
        Modulo modulo = new Modulo(nombre, curso);
        
        try {
            moduloDAO.guardar(modulo);
            System.out.println("Modulo creado con ID: " + modulo.getId() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    // MATRICULAS

    private static void matricularAlumno() {
        System.out.println("\nMATRICULAR ALUMNO");
        listarAlumnos();
        Long idAlumno = leerLong("ID del alumno: ");
        
        Alumno alumno = alumnoDAO.buscarPorId(idAlumno);
        if (alumno == null) {
            System.out.println("Alumno no encontrado\n");
            return;
        }
        
        listarModulos();
        Long idModulo = leerLong("ID del modulo: ");
        
        Modulo modulo = moduloDAO.buscarPorId(idModulo);
        if (modulo == null) {
            System.out.println("Modulo no encontrado\n");
            return;
        }
        
        if (alumno.getModulos().contains(modulo)) {
            System.out.println("El alumno ya esta matriculado en este modulo\n");
            return;
        }
        
        try {
            alumno.addModulo(modulo);
            alumnoDAO.actualizar(alumno);
            System.out.println(alumno.getNombre() + " matriculado en " + modulo.getNombre() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void desmatricularAlumno() {
        System.out.println("\nDESMATRICULAR ALUMNO");
        Long idAlumno = leerLong("ID del alumno: ");
        
        Alumno alumno = alumnoDAO.buscarPorId(idAlumno);
        if (alumno == null) {
            System.out.println("Alumno no encontrado\n");
            return;
        }
        
        if (alumno.getModulos().isEmpty()) {
            System.out.println("El alumno no tiene matriculas\n");
            return;
        }
        
        System.out.println("Modulos de " + alumno.getNombre() + ":");
        for (Modulo m : alumno.getModulos()) {
            System.out.println("  " + m.getId() + " - " + m.getNombre());
        }
        
        Long idModulo = leerLong("ID del modulo a desmatricular: ");
        
        Modulo modulo = moduloDAO.buscarPorId(idModulo);
        if (modulo == null || !alumno.getModulos().contains(modulo)) {
            System.out.println("El alumno no esta matriculado en ese modulo\n");
            return;
        }
        
        try {
            alumno.getModulos().remove(modulo);
            modulo.getAlumnos().remove(alumno);
            alumnoDAO.actualizar(alumno);
            System.out.println(alumno.getNombre() + " desmatriculado de " + modulo.getNombre() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    // MODIFICAR

    private static void modificarAlumno() {
        System.out.println("\nMODIFICAR ALUMNO");
        Long id = leerLong("ID del alumno: ");
        
        Alumno alumno = alumnoDAO.buscarPorId(id);
        if (alumno == null) {
            System.out.println("Alumno no encontrado\n");
            return;
        }
        
        System.out.println("Datos actuales: " + alumno.getNombre() + " " + alumno.getApellidos() 
            + " - " + alumno.getEmail());
        System.out.println("(Dejar en blanco para mantener valor actual)");
        
        String nombre = leerTextoOpcional("Nuevo nombre: ");
        String apellidos = leerTextoOpcional("Nuevos apellidos: ");
        String email = leerTextoOpcional("Nuevo email: ");
        
        if (!nombre.isEmpty()) alumno.setNombre(nombre);
        if (!apellidos.isEmpty()) alumno.setApellidos(apellidos);
        if (!email.isEmpty()) alumno.setEmail(email);
        
        try {
            alumnoDAO.actualizar(alumno);
            System.out.println("Alumno actualizado\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void modificarModulo() {
        System.out.println("\nMODIFICAR MODULO");
        Long id = leerLong("ID del modulo: ");
        
        Modulo modulo = moduloDAO.buscarPorId(id);
        if (modulo == null) {
            System.out.println("Modulo no encontrado\n");
            return;
        }
        
        System.out.println("Datos actuales: " + modulo.getNombre() + " - " + modulo.getCurso());
        System.out.println("(Dejar en blanco para mantener valor actual)");
        
        String nombre = leerTextoOpcional("Nuevo nombre: ");
        String curso = leerTextoOpcional("Nuevo curso: ");
        
        if (!nombre.isEmpty()) modulo.setNombre(nombre);
        if (!curso.isEmpty()) modulo.setCurso(curso);
        
        try {
            moduloDAO.actualizar(modulo);
            System.out.println("Modulo actualizado\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    // ELIMINAR

    private static void eliminarAlumno() {
        System.out.println("\nELIMINAR ALUMNO");
        Long id = leerLong("ID del alumno: ");
        
        Alumno alumno = alumnoDAO.buscarPorId(id);
        if (alumno == null) {
            System.out.println("Alumno no encontrado\n");
            return;
        }
        
        System.out.println("Alumno: " + alumno.getNombre() + " " + alumno.getApellidos());
        String confirmacion = leerTexto("Confirmar eliminacion (s/n): ");
        
        if (confirmacion.equalsIgnoreCase("s")) {
            try {
                alumnoDAO.eliminar(id);
                System.out.println("Alumno eliminado\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        } else {
            System.out.println("Operacion cancelada\n");
        }
    }

    private static void eliminarModulo() {
        System.out.println("\nELIMINAR MODULO");
        Long id = leerLong("ID del modulo: ");
        
        Modulo modulo = moduloDAO.buscarPorId(id);
        if (modulo == null) {
            System.out.println("Modulo no encontrado\n");
            return;
        }
        
        System.out.println("Modulo: " + modulo.getNombre());
        String confirmacion = leerTexto("Confirmar eliminacion (s/n): ");
        
        if (confirmacion.equalsIgnoreCase("s")) {
            try {
                moduloDAO.eliminar(id);
                System.out.println("Modulo eliminado\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        } else {
            System.out.println("Operacion cancelada\n");
        }
    }

    // METODOS AUXILIARES

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private static String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido");
            }
        }
    }

    private static Long leerLong(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido");
            }
        }
    }

    private static void cerrarAplicacion() {
        System.out.println("\nCerrando aplicacion...");
        JPAUtil.shutdown();
        System.out.println("Conexion cerrada. Hasta pronto!\n");
        scanner.close();
    }
}