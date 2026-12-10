package co.edu.ue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.edu.ue.entities.EvaluacionActividad;
import co.edu.ue.interfaces.EvaluacionActividadI;
import co.edu.ue.jpa.EvaluacionActividadJpa;

@Repository
public class EvaluacionActividadRepository implements EvaluacionActividadI {

    private final EvaluacionActividadJpa evaluacionActividadJpa;

    public EvaluacionActividadRepository(EvaluacionActividadJpa evaluacionActividadJpa) {
        this.evaluacionActividadJpa = evaluacionActividadJpa;
    }

    @Override
    public List<EvaluacionActividad> getListEvaluacionesActividad() {
        return evaluacionActividadJpa.findAll();
    }

    @Override
    public List<EvaluacionActividad> saveEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
        evaluacionActividadJpa.save(evaluacionActividad);
        return evaluacionActividadJpa.findAll();
    }

    @Override
    public EvaluacionActividad updateEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
        return evaluacionActividadJpa.save(evaluacionActividad);
    }

    @Override
    public Optional<EvaluacionActividad> getEvaluacionActividadByCode(int id) {
        return evaluacionActividadJpa.findById(id);
    }

    @Override
    public List<EvaluacionActividad> removeByCode(int id) {
        evaluacionActividadJpa.deleteById(id);
        return evaluacionActividadJpa.findAll();
    }
}