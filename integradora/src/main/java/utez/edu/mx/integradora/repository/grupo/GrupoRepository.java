package utez.edu.mx.integradora.repository.grupo;

import utez.edu.mx.integradora.model.grupo.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    @Query("SELECT DISTINCT g FROM Grupo g " +
           "JOIN Materia m ON g.generacion.carrera.id = m.carrera.id " +
           "WHERE m.profesor.id = :idProfesor " +
           "AND g.cuatrimestreActual = m.cuatrimestre " +
           "AND g.estatus = 'ACTIVO'")
    List<Grupo> findGruposActivosPorProfesor(@Param("idProfesor") Long idProfesor);
}
