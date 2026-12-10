package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entity.PerfilUsuario;

public interface PerfilUsuarioJpa
        extends JpaRepository<PerfilUsuario, Integer> {

}
