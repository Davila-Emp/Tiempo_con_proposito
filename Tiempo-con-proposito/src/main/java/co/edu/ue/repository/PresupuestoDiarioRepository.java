package co.edu.ue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.PresupuestoDiario;

// Repositorio para gestionar PresupuestoDiario en MySQL mediante JPA
@Repository
public interface PresupuestoDiarioRepository extends JpaRepository<PresupuestoDiario, Integer> {
}