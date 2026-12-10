
package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.Prioridad;

public interface PrioridadI {

    List<Prioridad> getListPrioridades();

    List<Prioridad> savePrioridad(Prioridad prioridad);

    Prioridad updatePrioridad(Prioridad prioridad);

    Optional<Prioridad> getPrioridadByCode(int id);

    List<Prioridad> removeByCode(int id);

}
