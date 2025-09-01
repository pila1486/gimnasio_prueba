
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Profesor;

public interface IProfesorService {
    
   public void crearProfesor(Profesor profe);
   public List<Profesor> getProfesores();
   public void deleteProfesor(Long id);
   public Profesor findProfesor(Long id);
   public void modificarProfesor(Profesor profe);
   
       
    
}
