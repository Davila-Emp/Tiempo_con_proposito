package co.edu.ue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
