
package my.app.gimnasioprueba.controller;


import java.util.List;
import my.app.gimnasioprueba.model.Profesor;
import my.app.gimnasioprueba.service.IProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ProfesorController {
    
    @Autowired
    IProfesorService profeService;
    
    @PostMapping("/profesor/crear")
    public void crearProfe(@RequestBody Profesor profe){
        
        profeService.crearProfesor(profe);
        
    }
    
    @GetMapping("/profesor/traer")
    public List<Profesor> traerProfesores (){
        
        return profeService.getProfesores();
    } 
    
    @GetMapping("/profesor/traerUno/{id}")
    public Profesor traerUnProfesor (@PathVariable Long id){
    
    return profeService.findProfesor(id);
    }
    
    @DeleteMapping("/profesor/borrar/{id}")
    public void deleteProfesor(@PathVariable Long id){
    
        profeService.deleteProfesor(id);
    }
    @PutMapping("/profesor/editar")
    public void editarProfesor(@RequestBody Profesor profe){
    
        profeService.modificarProfesor(profe);
    }
    
    
}
