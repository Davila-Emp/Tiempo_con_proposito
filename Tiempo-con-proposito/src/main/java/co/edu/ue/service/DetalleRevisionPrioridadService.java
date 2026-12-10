package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.DetalleRevisionPrioridad;
import co.edu.ue.repository.DetalleRevisionPrioridadRepository;

@Service
public class DetalleRevisionPrioridadService {
    private final DetalleRevisionPrioridadRepository repository;

    public DetalleRevisionPrioridadService(DetalleRevisionPrioridadRepository repository) {
        this.repository = repository;
    }

    public List<DetalleRevisionPrioridad> listar() {
        return repository.findAll();
    }

    public Optional<DetalleRevisionPrioridad> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public DetalleRevisionPrioridad guardar(DetalleRevisionPrioridad detalle) {
        return repository.save(detalle);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
