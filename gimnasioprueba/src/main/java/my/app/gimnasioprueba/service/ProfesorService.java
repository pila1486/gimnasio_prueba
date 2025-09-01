
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Profesor;
import my.app.gimnasioprueba.repository.IProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfesorService implements IProfesorService {
 @Autowired
 IProfesorRepository profeRepo;
    
    @Override
    public void crearProfesor(Profesor profe) {
    
      profeRepo.save(profe);
      
    }

    @Override
    public List<Profesor> getProfesores() {
    
    return profeRepo.findAll();
    }

    @Override
    public void deleteProfesor(Long id) {
    
        profeRepo.deleteById(id);

    }

    @Override
    public Profesor findProfesor(Long id) {
        
        return profeRepo.findById(id).orElse(null);
    }

    @Override
    public void modificarProfesor(Profesor profe) {
    
       this.crearProfesor(profe);
    
    }

}
