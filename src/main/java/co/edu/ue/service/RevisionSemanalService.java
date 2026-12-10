package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.RevisionSemanal;
import co.edu.ue.repository.RevisionSemanalRepository;

@Service
public class RevisionSemanalService {
    private final RevisionSemanalRepository repository;

    public RevisionSemanalService(RevisionSemanalRepository repository) {
        this.repository = repository;
    }

    public List<RevisionSemanal> listar() {
        return repository.findAll();
    }

    public Optional<RevisionSemanal> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public RevisionSemanal guardar(RevisionSemanal revision) {
        return repository.save(revision);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
