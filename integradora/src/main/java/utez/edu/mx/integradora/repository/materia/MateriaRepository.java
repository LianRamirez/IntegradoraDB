package utez.edu.mx.integradora.repository.materia;

import utez.edu.mx.integradora.model.materia.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
    List<Materia> findByCarreraIdAndCuatrimestre(Long idCarrera, Integer cuatrimestre);
    List<Materia> findByProfesorId(Long idProfesor);
}
