package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.CompromisoFijo;
import co.edu.ue.repository.CompromisoFijoRepository;

@Service
public class CompromisoFijoService {
    private final CompromisoFijoRepository repository;

    public CompromisoFijoService(CompromisoFijoRepository repository) {
        this.repository = repository;
    }

    public List<CompromisoFijo> listar() {
        return repository.findAll();
    }

    public Optional<CompromisoFijo> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public CompromisoFijo guardar(CompromisoFijo compromiso) {
        return repository.save(compromiso);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
