
package my.app.gimnasioprueba.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Profesor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    
    @OneToOne
    @JoinColumn(name = "id_clase", referencedColumnName = "id")
    private Clase claseProfe;
    
    
    @ManyToMany
    private List<Alumno> listaDeAlumnos;

    public Profesor() {
    }

    public Profesor(Long id, String nombre, String apellido, String dni, String telefono, Clase claseProfe) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.claseProfe = claseProfe;
    }
    
    
   
    
}
