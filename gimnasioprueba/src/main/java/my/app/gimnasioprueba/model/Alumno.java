
package my.app.gimnasioprueba.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter @Setter
public class Alumno {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String direccion;
    
    @ManyToMany
    private List<Profesor> listaProfesores;
    
    
    @ManyToMany
    private List<Clase> listaClases;

    public Alumno() {
    }

    public Alumno(Long id, String nombre, String apellido, String dni, String telefono, String direccion, List<Profesor> listaProfesores, List<Clase> listaClases) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.direccion = direccion;
        this.listaProfesores = listaProfesores;
        this.listaClases = listaClases;
    }
    
    
    
}
