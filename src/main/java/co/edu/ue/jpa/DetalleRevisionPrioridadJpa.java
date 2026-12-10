package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entity.DetalleRevisionPrioridad;

public interface DetalleRevisionPrioridadJpa
        extends JpaRepository<DetalleRevisionPrioridad, Integer> {

}