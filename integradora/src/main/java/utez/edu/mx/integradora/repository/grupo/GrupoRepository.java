package utez.edu.mx.integradora.repository.grupo;

import utez.edu.mx.integradora.model.grupo.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Long> {
}
