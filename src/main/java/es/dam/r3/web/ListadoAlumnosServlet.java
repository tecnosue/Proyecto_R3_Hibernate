package es.dam.r3.web;

import es.dam.r3.dao.AlumnoDAO;
import es.dam.r3.entity.Alumno;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/listadoAlumnos")
public class ListadoAlumnosServlet extends HttpServlet {
    
    private AlumnoDAO alumnoDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        this.alumnoDAO = new AlumnoDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 1. Obtener datos de la BD usando DAO (sin SQL)
        List<Alumno> alumnos = alumnoDAO.listarTodos();
        
        // 2. Pasar datos a la JSP
        request.setAttribute("alumnos", alumnos);
        
        // 3. Redirigir a la vista
        request.getRequestDispatcher("/listadoAlumnos.jsp").forward(request, response);
    }
}