
package my.app.gimnasioprueba.repository;

import my.app.gimnasioprueba.model.Clase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IClaseRepository extends JpaRepository<Clase, Long> {
    
}
