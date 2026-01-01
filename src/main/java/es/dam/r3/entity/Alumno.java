package es.dam.r3.entity;

import javax.persistence.*;  
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ALUMNO")  
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alumno")  
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)  
    private String nombre;
    
    @Column(name = "apellidos", nullable = false, length = 100)  
    private String apellidos;
    
    @Column(name = "email", nullable = false, length = 100, unique = true)  
    private String email;

    //RELACIÓN N:M CON MODULO
    @ManyToMany(fetch = FetchType.EAGER)  // EAGER = carga los módulos automáticamente
    @JoinTable(
        name = "MATRICULA",  // Nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "id_alumno"),  // Columna para Alumno
        inverseJoinColumns = @JoinColumn(name = "id_modulo")  // Columna para Modulo
    )
    private Set<Modulo> modulos = new HashSet<>();  // HashSet evita duplicados

    //Constructor vacío OBLIGATORIO para JPA/Hibernate
    public Alumno() {}

    public Alumno(String nombre, String apellidos, String email) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
    }

    //Getters y Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Set<Modulo> getModulos() { return modulos; }
    public void setModulos(Set<Modulo> modulos) { this.modulos = modulos; }

    //Método HELPER para relaciones bidireccionales
    public void addModulo(Modulo modulo) {
        this.modulos.add(modulo);
        modulo.getAlumnos().add(this);  // Mantiene sincronizada la relación inversa
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", modulos=" + modulos.size() + " matriculados" +  //Muestra info de la relación
                '}';
    }
    
}