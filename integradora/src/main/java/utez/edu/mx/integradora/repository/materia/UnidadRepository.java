package utez.edu.mx.integradora.repository.materia;

import utez.edu.mx.integradora.model.materia.Unidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UnidadRepository extends JpaRepository<Unidad, Long> {
    List<Unidad> findByMateriaIdOrderByNumeroUnidadAsc(Long idMateria);
    long countByMateriaCarreraIdAndMateriaCuatrimestre(Long idCarrera, Integer cuatrimestre);
    boolean existsByMateriaIdAndNumeroUnidad(Long idMateria, Integer numeroUnidad);
}
