package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.EvaluacionActividad;
import co.edu.ue.repository.EvaluacionActividadRepository;

@Service
public class EvaluacionActividadService {
    private final EvaluacionActividadRepository repository;

    public EvaluacionActividadService(EvaluacionActividadRepository repository) {
        this.repository = repository;
    }

    public List<EvaluacionActividad> listar() {
        return repository.getListEvaluacionesActividad();
    }

    public Optional<EvaluacionActividad> buscarPorId(int id) {
        return repository.getEvaluacionActividadByCode(id);
    }

    public boolean existe(int id) {
        return repository.getEvaluacionActividadByCode(id).isPresent();
    }

    public EvaluacionActividad guardar(EvaluacionActividad evaluacionActividad) {
        return repository.updateEvaluacionActividad(evaluacionActividad);
    }

    public void eliminar(int id) {
        repository.removeByCode(id);
    }
}
