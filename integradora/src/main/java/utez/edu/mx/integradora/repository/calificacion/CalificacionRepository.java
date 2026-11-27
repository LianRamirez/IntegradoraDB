package utez.edu.mx.integradora.repository.calificacion;

import utez.edu.mx.integradora.model.calificacion.Calificacion;
import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
List<Calificacion> findByEstudianteIdOrderByCuatrimestreCursadoAsc(Long idEstudiante);

    Optional<Calificacion> findByEstudianteIdAndUnidadIdAndGrupoId(
            Long idEstudiante, Long idUnidad, Long idGrupo);

    long countByGrupoIdAndCuatrimestreCursadoAndEstudianteEstadoAndCalificacionIsNotNull(
            Long idGrupo, Integer cuatrimestreCursado, EstadoEstudiante estado);

    boolean existsByEstudianteIdAndUnidadIdAndGrupoIdAndCalificacionIsNotNull(
            Long idEstudiante, Long idUnidad, Long idGrupo);
}
