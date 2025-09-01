
package my.app.gimnasioprueba.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter @Getter
public class Clase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String nombre_clase;
    private double precio;
    private String dias;
    
    @OneToOne (mappedBy = "claseProfe")
    @JsonIgnore
    private Profesor profeClase;
    
    @ManyToMany
    private List<Alumno> listaAlumno;

    public Clase() {
    }

    public Clase(Long id, String nombre_clase, double precio, String dias, Profesor profeClase) {
        this.id = id;
        this.nombre_clase = nombre_clase;
        this.precio = precio;
        this.dias = dias;
        this.profeClase = profeClase;
    }
    
    
    
}
