package utez.edu.mx.integradora.repository.calificacion;

import utez.edu.mx.integradora.model.calificacion.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
}
