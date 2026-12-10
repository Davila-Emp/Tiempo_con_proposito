package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.Semana;
import co.edu.ue.repository.SemanaRepository;

@Service
public class SemanaService {
    private final SemanaRepository repository;

    public SemanaService(SemanaRepository repository) {
        this.repository = repository;
    }

    public List<Semana> listar() {
        return repository.findAll();
    }

    public Optional<Semana> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public Semana guardar(Semana semana) {
        return repository.save(semana);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
