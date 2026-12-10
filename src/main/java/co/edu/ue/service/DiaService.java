package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.Dia;
import co.edu.ue.repository.DiaRepository;

@Service
public class DiaService {
    private final DiaRepository repository;

    public DiaService(DiaRepository repository) {
        this.repository = repository;
    }

    public List<Dia> listar() {
        return repository.findAll();
    }

    public Optional<Dia> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public Dia guardar(Dia dia) {
        return repository.save(dia);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
