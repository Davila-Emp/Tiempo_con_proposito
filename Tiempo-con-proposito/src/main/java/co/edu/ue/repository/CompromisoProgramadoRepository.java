package co.edu.ue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.CompromisoProgramado;

// Repositorio para gestionar CompromisoProgramado en MySQL mediante JPA
@Repository
public interface CompromisoProgramadoRepository extends JpaRepository<CompromisoProgramado, Integer> {
}
