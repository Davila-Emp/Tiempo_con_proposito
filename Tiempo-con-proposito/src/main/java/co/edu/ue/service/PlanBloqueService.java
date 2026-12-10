package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.PlanBloque;
import co.edu.ue.repository.PlanBloqueRepository;

@Service
public class PlanBloqueService {
    private final PlanBloqueRepository repository;

    public PlanBloqueService(PlanBloqueRepository repository) {
        this.repository = repository;
    }

    public List<PlanBloque> listar() {
        return repository.findAll();
    }

    public Optional<PlanBloque> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public PlanBloque guardar(PlanBloque planBloque) {
        return repository.save(planBloque);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
