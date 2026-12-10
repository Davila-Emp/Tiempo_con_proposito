
package co.edu.ue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.edu.ue.entities.Prioridad;
import co.edu.ue.interfaces.PrioridadI;
import co.edu.ue.jpa.PrioridadJpa;

@Repository
public class PrioridadRepository implements PrioridadI {

    private final PrioridadJpa prioridadJpa;

    PrioridadRepository(PrioridadJpa prioridadJpa) {
        this.prioridadJpa = prioridadJpa;
    }

    public List<Prioridad> getListPrioridades() {
        return prioridadJpa.findAll();
    }

    @Override
    public List<Prioridad> savePrioridad(Prioridad prioridad) {
        prioridadJpa.save(prioridad);
        return prioridadJpa.findAll();
    }

    @Override
    public Prioridad updatePrioridad(Prioridad prioridad) {
        return prioridadJpa.save(prioridad);
    }

    @Override
    public Optional<Prioridad> getPrioridadByCode(int id) {
        return prioridadJpa.findById(id);
    }

    @Override
    public List<Prioridad> removeByCode(int id) {
        prioridadJpa.deleteById(id);
        return prioridadJpa.findAll();
    }
}
