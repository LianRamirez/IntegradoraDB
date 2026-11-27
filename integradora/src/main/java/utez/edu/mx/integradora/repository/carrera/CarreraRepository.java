package utez.edu.mx.integradora.repository.carrera;

import utez.edu.mx.integradora.model.carrera.Carrera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarreraRepository extends JpaRepository<Carrera, Long> {
    boolean existsByClave(String clave);
}
