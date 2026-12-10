package co.edu.ue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entities.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Integer> {
}
