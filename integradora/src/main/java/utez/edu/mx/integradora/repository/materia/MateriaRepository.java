package utez.edu.mx.integradora.repository.materia;

import utez.edu.mx.integradora.model.materia.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
}
