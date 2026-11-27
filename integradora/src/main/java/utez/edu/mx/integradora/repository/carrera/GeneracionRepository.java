package utez.edu.mx.integradora.repository.carrera;

import utez.edu.mx.integradora.model.carrera.Generacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GeneracionRepository extends JpaRepository<Generacion, Long> {
    List<Generacion> findByCarreraId(Long idCarrera);
}
