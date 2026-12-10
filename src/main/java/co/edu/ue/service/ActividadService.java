package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.Actividad;
import co.edu.ue.repository.ActividadRepository;

@Service
public class ActividadService {
    private final ActividadRepository repository;

    public ActividadService(ActividadRepository repository) {
        this.repository = repository;
    }

    public List<Actividad> listar() {
        return repository.findAll();
    }

    public Optional<Actividad> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public Actividad guardar(Actividad actividad) {
        return repository.save(actividad);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
