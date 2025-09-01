
package my.app.gimnasioprueba.repository;

import my.app.gimnasioprueba.model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProfesorRepository extends JpaRepository<Profesor, Long>{
    
}
