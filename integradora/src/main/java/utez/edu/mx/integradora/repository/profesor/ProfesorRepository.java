package utez.edu.mx.integradora.repository.profesor;

import utez.edu.mx.integradora.model.profesor.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    boolean existsByNumeroEmpleado(String numeroEmpleado);
    boolean existsByUsuarioId(Long idUsuario);
}
