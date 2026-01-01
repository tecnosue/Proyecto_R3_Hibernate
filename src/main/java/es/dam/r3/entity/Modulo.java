package es.dam.r3.entity;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "MODULO")
public class Modulo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_modulo")
    private Long id;
    
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "curso", nullable = false, length = 20)
    private String curso;
    
    // Relación inversa: mappedBy = "modulos" hace referencia al atributo "modulos" en Alumno
    @ManyToMany(mappedBy = "modulos", fetch = FetchType.EAGER)
    private Set<Alumno> alumnos = new HashSet<>();
    
    // Constructor vacío OBLIGATORIO
    public Modulo() {}
    
    public Modulo(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    
    public Set<Alumno> getAlumnos() { return alumnos; }
    public void setAlumnos(Set<Alumno> alumnos) { this.alumnos = alumnos; }
    
    // Helper para relación bidireccional
    public void addAlumno(Alumno alumno) {
        this.alumnos.add(alumno);
        alumno.getModulos().add(this);
    }

    @Override
    public String toString() {
        return "Modulo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", curso='" + curso + '\'' +
                ", alumnos=" + alumnos.size() + " matriculados" +
                '}';
    }
}