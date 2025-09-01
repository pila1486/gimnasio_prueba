
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Alumno;
import my.app.gimnasioprueba.repository.IAlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlumnoService implements IAlumnoService{
    
    @Autowired
    IAlumnoRepository alumnoRepo;

    @Override
    public void crearAlumno(Alumno alumno) {
       
        alumnoRepo.save(alumno);
    }

    @Override
    public List<Alumno> getAlumnos() {
        
        return alumnoRepo.findAll();
    }

    @Override
    public void deleteAlumno(Long id) {
        
        alumnoRepo.deleteById(id);
    }

    @Override
    public Alumno findAlumno(Long id) {
        
      return  alumnoRepo.findById(id).orElse(null);
    }

    @Override
    public void modificarAlumno(Alumno alumno) {
        
        this.crearAlumno(alumno);
        
    }


}
