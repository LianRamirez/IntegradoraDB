package utez.edu.mx.integradora.repository.estudiante;

import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByGrupoIdAndEstado(Long idGrupo, EstadoEstudiante estado);
    List<Estudiante> findByGrupoId(Long idGrupo);
    List<Estudiante> findByEstado(EstadoEstudiante estado);
    Optional<Estudiante> findByMatricula(String matricula);
    boolean existsByMatricula(String matricula);
    boolean existsByUsuarioId(Long idUsuario);
}
