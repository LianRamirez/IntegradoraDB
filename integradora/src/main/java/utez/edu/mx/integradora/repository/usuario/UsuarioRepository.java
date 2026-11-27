package utez.edu.mx.integradora.repository.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import utez.edu.mx.integradora.model.usuario.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
}