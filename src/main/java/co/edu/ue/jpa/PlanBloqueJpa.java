package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entity.PlanBloque;

public interface PlanBloqueJpa
        extends JpaRepository<PlanBloque, Integer> {

}