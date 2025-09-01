
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Alumno;
import my.app.gimnasioprueba.model.Profesor;


public interface IAlumnoService {
          
   public void crearAlumno(Alumno alumno);
   public List<Alumno> getAlumnos();
   public void deleteAlumno(Long id);
   public Alumno findAlumno(Long id);
   public void modificarAlumno(Alumno alumno);
    
}
