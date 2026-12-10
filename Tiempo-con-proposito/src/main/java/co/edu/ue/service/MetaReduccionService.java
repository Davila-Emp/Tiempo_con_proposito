package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.MetaReduccion;
import co.edu.ue.repository.MetaReduccionRepository;

@Service
public class MetaReduccionService {
    private final MetaReduccionRepository repository;

    public MetaReduccionService(MetaReduccionRepository repository) {
        this.repository = repository;
    }

    public List<MetaReduccion> listar() {
        return repository.findAll();
    }

    public Optional<MetaReduccion> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public MetaReduccion guardar(MetaReduccion meta) {
        return repository.save(meta);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
