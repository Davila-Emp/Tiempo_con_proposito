package co.edu.ue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.edu.ue.entities.EstadoEvaluacion;
import co.edu.ue.interfaces.EstadoEvaluacionI;
import co.edu.ue.jpa.EstadoEvaluacionJpa;

@Repository
public class EstadoEvaluacionRepository implements EstadoEvaluacionI {

    private final EstadoEvaluacionJpa estadoEvaluacionJpa;

    EstadoEvaluacionRepository(EstadoEvaluacionJpa estadoEvaluacionJpa) {
        this.estadoEvaluacionJpa = estadoEvaluacionJpa;
    }

    @Override
    public List<EstadoEvaluacion> getListEstadosEvaluacion() {
        return estadoEvaluacionJpa.findAll();
    }

    @Override
    public List<EstadoEvaluacion> saveEstadoEvaluacion(EstadoEvaluacion estadoEvaluacion) {
        estadoEvaluacionJpa.save(estadoEvaluacion);
        return estadoEvaluacionJpa.findAll();
    }

    @Override
    public EstadoEvaluacion updateEstadoEvaluacion(EstadoEvaluacion estadoEvaluacion) {
        return estadoEvaluacionJpa.save(estadoEvaluacion);
    }

    @Override
    public Optional<EstadoEvaluacion> getEstadoEvaluacionByCode(int id) {
        return estadoEvaluacionJpa.findById(id);
    }

    @Override
    public List<EstadoEvaluacion> removeByCode(int id) {
        estadoEvaluacionJpa.deleteById(id);
        return estadoEvaluacionJpa.findAll();
    }
}