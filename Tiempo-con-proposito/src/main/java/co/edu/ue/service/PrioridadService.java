package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.Prioridad;
import co.edu.ue.repository.PrioridadRepository;

@Service
public class PrioridadService {
    private final PrioridadRepository repository;

    public PrioridadService(PrioridadRepository repository) {
        this.repository = repository;
    }

    public List<Prioridad> listar() {
        return repository.getListPrioridades();
    }

    public Optional<Prioridad> buscarPorId(int id) {
        return repository.getPrioridadByCode(id);
    }

    public boolean existe(int id) {
        return repository.getPrioridadByCode(id).isPresent();
    }

    public Prioridad guardar(Prioridad prioridad) {
        return repository.updatePrioridad(prioridad);
    }

    public void eliminar(int id) {
        repository.removeByCode(id);
    }
}
