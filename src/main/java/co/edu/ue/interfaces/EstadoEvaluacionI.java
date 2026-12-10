
package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.EstadoEvaluacion;

public interface EstadoEvaluacionI {

    List<EstadoEvaluacion> getListEstadosEvaluacion();

    List<EstadoEvaluacion> saveEstadoEvaluacion(EstadoEvaluacion estadoEvaluacion);

    EstadoEvaluacion updateEstadoEvaluacion(EstadoEvaluacion estadoEvaluacion);

    Optional<EstadoEvaluacion> getEstadoEvaluacionByCode(int id);

    List<EstadoEvaluacion> removeByCode(int id);

}
