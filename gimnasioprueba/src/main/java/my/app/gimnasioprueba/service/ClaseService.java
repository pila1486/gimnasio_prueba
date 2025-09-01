
package my.app.gimnasioprueba.service;

import java.util.List;
import my.app.gimnasioprueba.model.Clase;
import my.app.gimnasioprueba.repository.IClaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClaseService implements IClaseService {
    
    @Autowired
    IClaseRepository claseRepo;
    

    @Override
    public void crearClase(Clase clase) {
        
        claseRepo.save(clase);
    }

    @Override
    public List<Clase> getClases() {
       
        return claseRepo.findAll();
    }

    @Override
    public void deleteClase(Long id) {
        
        claseRepo.deleteById(id);
    }

    @Override
    public Clase findClase(Long id) {
        
        return claseRepo.findById(id).orElse(null);
    }

    @Override
    public void modificarClase(Clase clase) {
        
        this.crearClase(clase);
        
    }

  
}
