
package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.EvaluacionActividad;

public interface EvaluacionActividadI {

    List<EvaluacionActividad> getListEvaluacionesActividad();

    List<EvaluacionActividad> saveEvaluacionActividad(EvaluacionActividad evaluacionActividad);

    EvaluacionActividad updateEvaluacionActividad(EvaluacionActividad evaluacionActividad);

    Optional<EvaluacionActividad> getEvaluacionActividadByCode(int id);

    List<EvaluacionActividad> removeByCode(int id);

}
