package utez.edu.mx.integradora.repository.estudiante;

import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByGrupoIdAndEstado(Long idGrupo, EstadoEstudiante estado);
    List<Estudiante> findByGrupoId(Long idGrupo);
    boolean existsByMatricula(String matricula);
}
