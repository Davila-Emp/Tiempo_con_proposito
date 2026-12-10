package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.EstadoEvaluacion;
import co.edu.ue.repository.EstadoEvaluacionRepository;

@Service
public class EstadoEvaluacionService {
    private final EstadoEvaluacionRepository repository;

    public EstadoEvaluacionService(EstadoEvaluacionRepository repository) {
        this.repository = repository;
    }

    public List<EstadoEvaluacion> listar() {
        return repository.getListEstadosEvaluacion();
    }

    public Optional<EstadoEvaluacion> buscarPorId(int id) {
        return repository.getEstadoEvaluacionByCode(id);
    }

    public boolean existe(int id) {
        return repository.getEstadoEvaluacionByCode(id).isPresent();
    }

    public EstadoEvaluacion guardar(EstadoEvaluacion estadoEvaluacion) {
        return repository.updateEstadoEvaluacion(estadoEvaluacion);
    }

    public void eliminar(int id) {
        repository.removeByCode(id);
    }
}
