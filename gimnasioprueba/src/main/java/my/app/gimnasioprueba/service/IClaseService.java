
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Clase;
import my.app.gimnasioprueba.model.Profesor;


public interface IClaseService {
            
   public void crearClase(Clase clase);
   public List<Clase> getClases();
   public void deleteClase(Long id);
   public Clase findClase(Long id);
   public void modificarClase(Clase clase);
    
}
