
package my.app.gimnasioprueba.controller;

import my.app.gimnasioprueba.model.Clase;
import my.app.gimnasioprueba.service.IClaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ClaseController {

@Autowired
IClaseService claseService;

 @PostMapping("/clase/crear")
    public void crearClase(@RequestBody Clase clase){
        
     claseService.crearClase(clase);
        
    }

}
